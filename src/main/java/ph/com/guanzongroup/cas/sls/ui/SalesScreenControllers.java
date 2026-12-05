package ph.com.guanzongroup.cas.sls.ui;

import ph.com.guanzongroup.cas.sls.VSP;
import ph.com.guanzongroup.cas.sls.SalesCommitment;
import java.sql.SQLException;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.sls.SalesInquiry;
import ph.com.guanzongroup.cas.sls.SalesInquirySources;
import ph.com.guanzongroup.cas.sls.Salesman;
import ph.com.guanzongroup.cas.sls.SalesAgent;
import ph.com.guanzongroup.cas.sls.SalesGiveaways;
import ph.com.guanzongroup.cas.sls.RequirementsSource;
import ph.com.guanzongroup.cas.sls.RequirementsSourcePerGroup;
import ph.com.guanzongroup.cas.sls.SalesBankApplication;
import ph.com.guanzongroup.cas.sls.CustomerInquiryFollowUp;
import ph.com.guanzongroup.cas.sls.SalesReservation;
import ph.com.guanzongroup.cas.sls.services.SalesControllers;

/**
 * The one sales transaction / record a screen works on. The screens call
 * {@code SalesReservation()} etc. many times and expect the same object
 * (cas-sales' SalesControllers kept one per factory; SalesControllers gives a
 * new one per call), so the screen keeps it here.
 */
public class SalesScreenControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;
    private SalesInquiry poSalesInquiry;
    private SalesInquirySources poSalesInquirySources;
    private Salesman poSalesman;
    private SalesAgent poSalesAgent;
    private SalesGiveaways poSalesGiveaways;
    private RequirementsSource poRequirementsSource;
    private RequirementsSourcePerGroup poRequirementsSourcePerGroup;
    private SalesBankApplication poSalesBankApplication;
    private CustomerInquiryFollowUp poCustomerInquiryFollowUp;
    private SalesReservation poSalesReservation;
    private SalesCommitment poSalesCommitment;
    private VSP poVSP;

    public SalesScreenControllers(GRiderCAS foGRider, LogWrapper foLogWrapper) {
        poGRider = foGRider;
        poLogWrapper = foLogWrapper;
    }

    public SalesInquiry SalesInquiry() {
        if (poSalesInquiry == null) {
            poSalesInquiry = new SalesControllers(poGRider, poLogWrapper).SalesInquiry();
        }
        return poSalesInquiry;
    }

    public SalesInquirySources SalesInquirySources() throws SQLException, GuanzonException {
        if (poSalesInquirySources == null) {
            poSalesInquirySources = new SalesControllers(poGRider, poLogWrapper).SalesInquirySources();
        }
        return poSalesInquirySources;
    }

    public Salesman Salesman() {
        if (poSalesman == null) {
            poSalesman = new SalesControllers(poGRider, poLogWrapper).Salesman();
        }
        return poSalesman;
    }

    public SalesAgent SalesAgent() {
        if (poSalesAgent == null) {
            poSalesAgent = new SalesControllers(poGRider, poLogWrapper).SalesAgent();
        }
        return poSalesAgent;
    }

    public SalesGiveaways SalesGiveaways() {
        if (poSalesGiveaways == null) {
            poSalesGiveaways = new SalesControllers(poGRider, poLogWrapper).SalesGiveaways();
        }
        return poSalesGiveaways;
    }

    public RequirementsSource RequirementsSource() {
        if (poRequirementsSource == null) {
            poRequirementsSource = new SalesControllers(poGRider, poLogWrapper).RequirementsSource();
        }
        return poRequirementsSource;
    }

    public RequirementsSourcePerGroup RequirementsSourcePerGroup() {
        if (poRequirementsSourcePerGroup == null) {
            poRequirementsSourcePerGroup = new SalesControllers(poGRider, poLogWrapper).RequirementsSourcePerGroup();
        }
        return poRequirementsSourcePerGroup;
    }

    public SalesBankApplication SalesBankApplication() {
        if (poSalesBankApplication == null) {
            poSalesBankApplication = new SalesControllers(poGRider, poLogWrapper).SalesBankApplication();
        }
        return poSalesBankApplication;
    }

    public CustomerInquiryFollowUp CustomerInquiryFollowUp() {
        if (poCustomerInquiryFollowUp == null) {
            poCustomerInquiryFollowUp = new SalesControllers(poGRider, poLogWrapper).CustomerInquiryFollowUp();
        }
        return poCustomerInquiryFollowUp;
    }

    public SalesReservation SalesReservation() throws SQLException, GuanzonException {
        if (poSalesReservation == null) {
            poSalesReservation = new SalesControllers(poGRider, poLogWrapper).SalesReservation();
        }
        return poSalesReservation;
    }

    public SalesCommitment SalesCommitment() {
        if (poSalesCommitment == null) {
            poSalesCommitment = new SalesControllers(poGRider, poLogWrapper).SalesCommitment();
        }
        return poSalesCommitment;
    }

    public VSP VSP() {
        if (poVSP == null) {
            poVSP = new SalesControllers(poGRider, poLogWrapper).VSP();
        }
        return poVSP;
    }
}
