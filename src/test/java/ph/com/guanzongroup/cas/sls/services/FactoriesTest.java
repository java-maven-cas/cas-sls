package ph.com.guanzongroup.cas.sls.services;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNotSame;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import org.junit.Test;
import ph.com.guanzongroup.cas.sls.mcpromo.services.PromoControllers;
import ph.com.guanzongroup.cas.sls.mcpromo.services.PromoModels;
import ph.com.guanzongroup.cas.sls.ui.SalesScreenControllers;

/** The factories give a new object per call; without the driver they give nothing (as cas-sales). */
public class FactoriesTest {

    @Test
    public void withoutTheDriverNothingIsBuilt() throws Exception {
        SalesControllers lo = new SalesControllers(null, null);
        assertNull(lo.SalesInquiry());
        assertNull(lo.SalesInquirySources());
        assertNull(lo.Salesman());
        assertNull(lo.SalesAgent());
        assertNull(lo.SalesGiveaways());
        assertNull(lo.RequirementsSource());
        assertNull(lo.RequirementsSourcePerGroup());
        assertNull(lo.SalesBankApplication());
        assertNull(lo.CustomerInquiryFollowUp());
        assertNull(lo.SalesReservation());
        assertNull(lo.SalesCommitment());
        assertNull(lo.VSP());
        assertNull(new SalesModels(null).SalesInquiryMaster());
        assertNull(new SalesModels(null).Sales_Reservation_Master());
        assertNull(new SalesModels(null).SalesCommitmentDetail());
        assertNull(new SalesModels(null).VspMaster());
        assertNull(new SalesModels(null).VehicleReleaseMaster());
        assertNull(new PromoModels(null).SalesPromotionMaster());
        assertNull(new PromoControllers(null, null).MCPromoSales());
    }

    @Test
    public void transactionsAreNewOnEachCall() throws Exception {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        SalesControllers lo = new SalesControllers(loDriver, null);
        assertNotNull(lo.SalesInquiry());
        assertNotSame(lo.SalesInquiry(), lo.SalesInquiry());
        assertNotSame(lo.SalesCommitment(), lo.SalesCommitment());
        assertNotSame(lo.VSP(), lo.VSP());
    }

    @Test
    public void theScreenKeepsOneObject() {
        GRiderCAS loDriver = mock(GRiderCAS.class);
        when(loDriver.getBranchCode()).thenReturn("M001");
        SalesScreenControllers lo = new SalesScreenControllers(loDriver, null);
        assertSame(lo.SalesInquiry(), lo.SalesInquiry());
        assertSame(lo.SalesCommitment(), lo.SalesCommitment());
    }
}
