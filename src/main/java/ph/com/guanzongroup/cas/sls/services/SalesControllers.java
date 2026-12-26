package ph.com.guanzongroup.cas.sls.services;

import ph.com.guanzongroup.cas.sls.VSP;
import ph.com.guanzongroup.cas.sls.SalesCommitment;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.appdriver.base.MiscUtil;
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

/**
 * Creates the sales controllers, set up as cas-sales' SalesControllers did,
 * with the same method names (sales commitment and VSP are not here yet). Each
 * call gives a new controller: the old factory kept one per factory, so hold
 * on to the one you work with (the screens keep theirs in
 * {@code ui.SalesScreenControllers}).
 */
public class SalesControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;

    public SalesControllers(GRiderCAS applicationDriver, LogWrapper logWrapper) {
        poGRider = applicationDriver;
        poLogWrapper = logWrapper;
    }

    public SalesInquiry SalesInquiry() {
        if (!driverSet("SalesInquiry")) {
            return null;
        }
        SalesInquiry loController = new SalesInquiry();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public SalesInquirySources SalesInquirySources() throws SQLException, GuanzonException {
        if (!driverSet("SalesInquirySources")) {
            return null;
        }
        SalesInquirySources loController = new SalesInquirySources();
        loController.setApplicationDriver(poGRider);
        loController.setWithParentClass(false);
        loController.setLogWrapper(poLogWrapper);
        loController.initialize();
        return loController;
    }

    public Salesman Salesman() {
        if (!driverSet("Salesman")) {
            return null;
        }
        Salesman loController = new Salesman();
        try {
            loController.setApplicationDriver(poGRider);
            loController.setWithParentClass(false);
            loController.setLogWrapper(poLogWrapper);
            loController.initialize();
        } catch (SQLException | GuanzonException ex) {
            //as SalesControllers: logged, and the controller is returned anyway
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        return loController;
    }

    public SalesAgent SalesAgent() {
        if (!driverSet("SalesAgent")) {
            return null;
        }
        SalesAgent loController = new SalesAgent();
        try {
            loController.setApplicationDriver(poGRider);
            loController.setWithParentClass(false);
            loController.setLogWrapper(poLogWrapper);
            loController.initialize();
        } catch (SQLException | GuanzonException ex) {
            //as SalesControllers: logged, and the controller is returned anyway
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        return loController;
    }

    public SalesGiveaways SalesGiveaways() {
        if (!driverSet("SalesGiveaways")) {
            return null;
        }
        SalesGiveaways loController = new SalesGiveaways();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public RequirementsSource RequirementsSource() {
        if (!driverSet("RequirementsSource")) {
            return null;
        }
        RequirementsSource loController = new RequirementsSource();
        try {
            loController.setApplicationDriver(poGRider);
            loController.setWithParentClass(false);
            loController.setLogWrapper(poLogWrapper);
            loController.initialize();
        } catch (SQLException | GuanzonException ex) {
            //as SalesControllers: logged, and the controller is returned anyway
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        return loController;
    }

    public RequirementsSourcePerGroup RequirementsSourcePerGroup() {
        if (!driverSet("RequirementsSourcePerGroup")) {
            return null;
        }
        RequirementsSourcePerGroup loController = new RequirementsSourcePerGroup();
        try {
            loController.setApplicationDriver(poGRider);
            loController.setWithParentClass(false);
            loController.setLogWrapper(poLogWrapper);
            loController.initialize();
        } catch (SQLException | GuanzonException ex) {
            //as SalesControllers: logged, and the controller is returned anyway
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        return loController;
    }

    public SalesBankApplication SalesBankApplication() {
        if (!driverSet("SalesBankApplication")) {
            return null;
        }
        SalesBankApplication loController = new SalesBankApplication();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public CustomerInquiryFollowUp CustomerInquiryFollowUp() {
        if (!driverSet("CustomerInquiryFollowUp")) {
            return null;
        }
        CustomerInquiryFollowUp loController = new CustomerInquiryFollowUp();
        try {
            loController.setApplicationDriver(poGRider);
            loController.setWithParentClass(false);
            loController.setLogWrapper(poLogWrapper);
            loController.initialize();
        } catch (SQLException | GuanzonException ex) {
            //as SalesControllers: logged, and the controller is returned anyway
            Logger.getLogger(getClass().getName()).log(Level.SEVERE, MiscUtil.getException(ex), ex);
        }
        return loController;
    }

    public SalesCommitment SalesCommitment() {
        if (!driverSet("SalesCommitment")) {
            return null;
        }
        SalesCommitment loController = new SalesCommitment();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public VSP VSP() {
        if (!driverSet("VSP")) {
            return null;
        }
        VSP loController = new VSP();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    public SalesReservation SalesReservation() throws SQLException, GuanzonException {
        if (!driverSet("SalesReservation")) {
            return null;
        }
        SalesReservation loController = new SalesReservation();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(true);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }

    private boolean driverSet(String fsName) {
        if (poGRider == null && poLogWrapper != null) {
            poLogWrapper.severe("SalesControllers." + fsName + ": Application driver is not set.");
        }
        return poGRider != null;
    }
}
