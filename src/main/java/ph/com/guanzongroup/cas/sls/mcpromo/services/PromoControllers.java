package ph.com.guanzongroup.cas.sls.mcpromo.services;

import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.appdriver.base.LogWrapper;
import ph.com.guanzongroup.cas.sls.mcpromo.MCPromoSales;

/**
 * Creates the MC promo controller, set up as cas-sales' PromoControllers did.
 * Each call gives a new controller (the old factory kept one per factory).
 */
public class PromoControllers {

    private final GRiderCAS poGRider;
    private final LogWrapper poLogWrapper;

    public PromoControllers(GRiderCAS applicationDriver, LogWrapper logWrapper) {
        poGRider = applicationDriver;
        poLogWrapper = logWrapper;
    }

    public MCPromoSales MCPromoSales() {
        if (poGRider == null) {
            if (poLogWrapper != null) {
                poLogWrapper.severe("PromoControllers.MCPromoSales: Application driver is not set.");
            }
            return null;
        }
        MCPromoSales loController = new MCPromoSales();
        loController.setApplicationDriver(poGRider);
        loController.setBranchCode(poGRider.getBranchCode());
        loController.setVerifyEntryNo(false);
        loController.setWithParent(false);
        loController.setLogWrapper(poLogWrapper);
        return loController;
    }
}
