package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.MedicalOfficer.Model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

public class MedicalExamination implements Serializable {


        private static final long serialVersionUID = 1L;

        private final String examinationId;
        private final String cadetId;
        private final LocalDate examinationDate;
        private final String findings;
        private final String fitnessAssessment;

        public MedicalExamination(String cadetId,
                                  LocalDate examinationDate,
                                  String findings,
                                  String fitnessAssessment) {

            this.examinationId = UUID.randomUUID().toString();
            this.cadetId = cadetId;
            this.examinationDate = examinationDate;
            this.findings = findings;
            this.fitnessAssessment = fitnessAssessment;
        }

        public String getExaminationId() {
            return examinationId;
        }

        public String getCadetId() {
            return cadetId;
        }

        public LocalDate getExaminationDate() {
            return examinationDate;
        }

        public String getFindings() {
            return findings;
        }

        public String getFitnessAssessment() {
            return fitnessAssessment;
        }

    }


