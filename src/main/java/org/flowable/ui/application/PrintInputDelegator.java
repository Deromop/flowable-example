package org.flowable.ui.application;

import org.flowable.engine.delegate.DelegateExecution;
import org.flowable.engine.delegate.JavaDelegate;
import org.springframework.stereotype.Service;

@Service
public class PrintInputDelegator implements JavaDelegate {

  @Override
  public void execute(DelegateExecution delegateExecution) {
    String input = (String) delegateExecution.getVariable("userinput");
    System.out.println("Userinput" + input);
  }
}






