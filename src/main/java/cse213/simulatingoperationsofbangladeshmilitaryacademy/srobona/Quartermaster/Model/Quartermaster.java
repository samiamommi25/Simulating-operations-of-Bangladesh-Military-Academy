package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.Quartermaster.Model;

import cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.NonUser.Model.User;

public class Quartermaster {



    public class Quartermaster1 extends User1 {

        private static final long serialVersionUID = 1L;

        public Quartermaster1(String userId, String name, String password) {
            super(userId, name, password);
        }

        @Override
        public String getRoleName() {
            return "Quartermaster";
        }
    }
}
