package ph.com.guanzongroup.cas.sls.validator;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class ValidatorFactoriesTest {

    @Test
    public void reservationIndustriesShareOneValidator() {
        //cas-sales had five identical copies (MP, MC, Vehicle, Monarch, LP)
        for (String lsIndustry : new String[]{"01", "02", "03", "04", "05"}) {
            assertEquals(lsIndustry, Sales_Reservation_Validator.class, Sales_Reservation_Validator_Factory.make(lsIndustry).getClass());
        }
    }

    @Test
    public void otherIndustriesHaveNoReservationValidatorQuirk() {
        //kept from cas-sales: no default
        assertNull(Sales_Reservation_Validator_Factory.make("99"));
        assertNull(SalesInquiryValidatorFactory.make("99"));
    }
}
