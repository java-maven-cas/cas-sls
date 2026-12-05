package ph.com.guanzongroup.cas.sls.mcpromo.services;

import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Master;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Province;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Branch_Area;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Brand;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Model;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_Model_Exception;
import ph.com.guanzongroup.cas.sls.mcpromo.model.Model_Sales_Promotion_GiveAway_Item;

/**
 * Creates the MC promo models (same method names, metadata and tables as
 * cas-sales' PromoModels). Each call gives a new model.
 */
public class PromoModels {

    private final GRiderCAS poGRider;

    public PromoModels(GRiderCAS applicationDriver) {
        poGRider = applicationDriver;
    }

    public Model_Sales_Promotion_Master SalesPromotionMaster() {
        return init(new Model_Sales_Promotion_Master(), "SalesPromotionMaster", "Model_Sales_Promotion_Master", "Sales_Promotion_Master");
    }

    public Model_Sales_Promotion_Province SalesPromotionProvince() {
        return init(new Model_Sales_Promotion_Province(), "SalesPromotionProvince", "Model_Sales_Promotion_Province", "Sales_Promotion_Province");
    }

    public Model_Sales_Promotion_Branch_Area SalesPromotionBranchArea() {
        return init(new Model_Sales_Promotion_Branch_Area(), "SalesPromotionBranchArea", "Model_Sales_Promotion_Branch_Area", "Sales_Promotion_Branch_Area");
    }

    public Model_Sales_Promotion_Brand SalesPromotionBrand() {
        return init(new Model_Sales_Promotion_Brand(), "SalesPromotionBrand", "Model_Sales_Promotion_Brand", "Sales_Promotion_Brand");
    }

    public Model_Sales_Promotion_Model SalesPromotionModel() {
        return init(new Model_Sales_Promotion_Model(), "SalesPromotionModel", "Model_Sales_Promotion_Model", "Sales_Promotion_Model");
    }

    public Model_Sales_Promotion_Model_Exception SalesPromotionModelException() {
        return init(new Model_Sales_Promotion_Model_Exception(), "SalesPromotionModelException", "Model_Sales_Promotion_Model_Exception", "Sales_Promotion_Model_Exception");
    }

    public Model_Sales_Promotion_GiveAway_Item SalesPromotionGiveAwayItem() {
        return init(new Model_Sales_Promotion_GiveAway_Item(), "SalesPromotionGiveAwayItem", "Model_Sales_Promotion_GiveAway_Item", "Sales_Promotion_GiveAway_Item");
    }

    private <T extends Model> T init(T foModel, String fsName, String fsXML, String fsTable) {
        if (poGRider == null) {
            System.err.println("PromoModels." + fsName + ": Application driver is not set.");
            return null;
        }
        foModel.setApplicationDriver(poGRider);
        foModel.setXML(fsXML);
        foModel.setTableName(fsTable);
        foModel.initialize();
        return foModel;
    }
}
