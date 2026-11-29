package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.MedicalOfficer.Model;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.NonUser.Model.User;

import java.io.Serializable;

public class MedicalOfficer extends User implements Serializable {



        private static final long serialVersionUID = 1L;

        public MedicalOfficer(String userId, String name, String password) {
            super  (userId, name, password);
        }

        @Override
        public String getRoleName() {
            return "Medical Officer";
        }
}

