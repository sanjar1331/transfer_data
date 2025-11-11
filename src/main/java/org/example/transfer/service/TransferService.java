package org.example.transfer.service;

import org.example.transfer.dto.TransferRequest;
import org.example.transfer.entity.ProcessedData;
import org.example.transfer.repository.ProcessedDataRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransferService {

    private final ProcessedDataRepository repository;
    private final EncryptionService encryptionService;
    private static final Logger log = LoggerFactory.getLogger(TransferService.class);

    public TransferService(ProcessedDataRepository repository, EncryptionService encryptionService) {
        this.repository = repository;
        this.encryptionService = encryptionService;
    }

    @Async
    @Transactional
    public void processAndSaveAfterDelay(TransferRequest request) {
        try {
            log.info("So'rov qabul qilindi. 5 soniya kutilmoqda... (Thread: {})", Thread.currentThread().getName());


            Thread.sleep(5000);

            log.info("5 soniya o'tdi. Ma'lumot DB2 ga saqlanmoqda...");


            ProcessedData data = new ProcessedData();
            data.setUsername(request.getUsername());
            data.setSourceData(request.getSourceData());

            String encryptedPass = encryptionService.encrypt(request.getRawPassword());
            data.setEncryptedPassword(encryptedPass);

            ProcessedData savedData = repository.save(data);

            log.info("Kechiktirilgan ma'lumot DB2 ga saqlandi, ID: {}", savedData.getId());

        } catch (InterruptedException e) {
            log.warn("Kechiktirish jarayoni to'xtatildi", e);
            Thread.currentThread().interrupt();
        } catch (Exception e) {
            log.error("Kechiktirilgan jarayonni saqlashda xatolik yuz berdi", e);
        }
    }
}