package ph.com.guanzongroup.cas.sls.validator;

import ph.com.guanzongroup.appdriver.iface.GValidator;

public class Sales_Reservation_Validator_Factory {

    public static GValidator make(String industryId) {
        switch (industryId) {
            case "01": //Mobile Phone
                return new Sales_Reservation_Validator();
            case "02": //Motorcycle
                return new Sales_Reservation_Validator();
            case "03": //Vehicle
                return new Sales_Reservation_Validator();
            case "04": //Hospitality
                return new Sales_Reservation_Validator();
            case "05": //Los Pedritos
                return new Sales_Reservation_Validator();
        }
        return null;
    }
}
