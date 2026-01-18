package org.flowable.ui.application;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
public class PrintHelloWorldDelegator implements JavaDelegate {


  @Override
  public void execute(DelegateExecution delegateExecution) {
    System.out.println("Hello World!");
  }
}



