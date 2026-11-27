package de.beispiel.kredit;

import io.camunda.client.annotation.JobWorker;
import io.camunda.client.api.response.ActivatedJob;
import java.util.Map;

/** Fictitious example: workers of the credit application (Spring, Camunda 8). */
public class KreditWorker {

  private final Auskunftei auskunftei;

  public KreditWorker(Auskunftei auskunftei) {
    this.auskunftei = auskunftei;
  }

  @JobWorker(type = "credit-score")
  public Map<String, Object> creditScore(ActivatedJob job) {
    Map<String, Object> v = job.getVariablesAsMap();
    int score = auskunftei.score((String) v.get("kundeId"));
    return Map.of("creditScore", score, "antragBetrag", v.get("betrag"));
  }

  @JobWorker                                   // without type: the job type is the method name
  public void rejectApplication(ActivatedJob job) {
    auskunftei.ablehnungMelden(job.getKey());
  }

  @JobWorker(type = "approve-application")
  public void approve(ActivatedJob job) {
    auskunftei.zusageMelden(job.getKey(), job.getVariable("zinssatz"));
  }

  @JobWorker(type = "notify-customer")
  public void notifyCustomer(ActivatedJob job) {
    auskunftei.benachrichtigen(job.getKey());
  }

  @JobWorker(type = "audit-log")                // execution listener of the process
  public void audit(ActivatedJob job) {
    auskunftei.protokollieren(job.getProcessInstanceKey());
  }
}
