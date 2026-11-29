package cse213.simulatingoperationsofbangladeshmilitaryacademy.srobona.NonUser.Model;

import java.io.Serializable;

public abstract class User {


    public abstract String getRoleName();

    public abstract class User1 implements Serializable {

        private static final long serialVersionUID = 1L;

        private String userId;
        private String name;
        private String password;

        public User1(String userId, String name, String password) {
            this.userId = userId;
            this.name = name;
            this.password = password;
        }

        public String getUserId() {
            return userId;
        }

        public String getName() {
            return name;
        }

        public String getPassword() {
            return password;
        }

        public abstract String getRoleName();
    }

}
