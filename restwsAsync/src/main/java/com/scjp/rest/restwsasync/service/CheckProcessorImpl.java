package com.scjp.rest.restwsasync.service;

import com.scjp.rest.restwsasync.model.ChecksList;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.container.AsyncResponse;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Service;

@Service
public class CheckProcessorImpl implements CheckProcessor {
    private final ResourceLoader resourceLoader;

    public CheckProcessorImpl(ResourceLoader resourceLoader) {
        this.resourceLoader = resourceLoader;
    }

    @Override
    public void processCheck(AsyncResponse asyncResponse, ChecksList checksList) {
//logic
        new Thread() {
        public void run(){
            if(checksList==null||checksList.getChecks()==null||checksList.getChecks().size()==0){
                asyncResponse.resume(new BadRequestException());
            }
           asyncResponse.resume(true);
        }

        }.start();

    }
}
