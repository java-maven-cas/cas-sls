package ph.com.guanzongroup.cas.sls.services;

import ph.com.guanzongroup.cas.sls.model.Model_Vsp_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Vehicle_Release_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Commitment_Detail;
import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.base.GRiderCAS;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Inquiry_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Inquiry_Detail;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Inquiry_Sources;
import ph.com.guanzongroup.cas.sls.model.Model_Salesman;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Agent;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Giveaways_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Giveaways_Item;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Inquiry_Requirements;
import ph.com.guanzongroup.cas.sls.model.Model_Bank_Application;
import ph.com.guanzongroup.cas.sls.model.Model_Requirement_Source;
import ph.com.guanzongroup.cas.sls.model.Model_Requirement_Source_PerGroup;
import ph.com.guanzongroup.cas.sls.model.Model_Customer_Inquiry_FollowUp;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Commitment_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Reservation_Master;
import ph.com.guanzongroup.cas.sls.model.Model_Sales_Reservation_Detail;

/**
 * Creates the sales models (same method names, metadata and tables as
 * cas-sales' SalesModels; commitment detail, VSP and vehicle release are not
 * here yet). Each call gives a new model: the old factory kept one per
 * factory.
 */
public class SalesModels {

    private final GRiderCAS poGRider;

    public SalesModels(GRiderCAS applicationDriver) {
        poGRider = applicationDriver;
    }

    public Model_Sales_Inquiry_Master SalesInquiryMaster() {
        return init(new Model_Sales_Inquiry_Master(), "SalesInquiryMaster", "Model_Sales_Inquiry_Master", "Sales_Inquiry_Master");
    }

    public Model_Sales_Inquiry_Detail SalesInquiryDetails() {
        return init(new Model_Sales_Inquiry_Detail(), "SalesInquiryDetails", "Model_Sales_Inquiry_Detail", "Sales_Inquiry_Detail");
    }

    public Model_Sales_Inquiry_Sources SalesInquirySources() {
        return init(new Model_Sales_Inquiry_Sources(), "SalesInquirySources", "Model_Sales_Inquiry_Sources", "Sales_Inquiry_Sources");
    }

    public Model_Salesman Salesman() {
        return init(new Model_Salesman(), "Salesman", "Model_Salesman", "Salesman");
    }

    public Model_Sales_Agent SalesAgent() {
        return init(new Model_Sales_Agent(), "SalesAgent", "Model_Sales_Agent", "Sales_Agent");
    }

    public Model_Sales_Giveaways_Master SalesGiveawaysMaster() {
        return init(new Model_Sales_Giveaways_Master(), "SalesGiveawaysMaster", "Model_Sales_Giveaways_Master", "Sales_Giveaways_Master");
    }

    public Model_Sales_Giveaways_Item SalesGiveawaysItem() {
        return init(new Model_Sales_Giveaways_Item(), "SalesGiveawaysItem", "Model_Sales_Giveaways_Item", "Sales_Giveaways_Item");
    }

    public Model_Sales_Inquiry_Requirements SalesInquiryRequirements() {
        return init(new Model_Sales_Inquiry_Requirements(), "SalesInquiryRequirements", "Model_Sales_Inquiry_Requirements", "Sales_Inquiry_Requirements");
    }

    public Model_Bank_Application BankApplication() {
        return init(new Model_Bank_Application(), "BankApplication", "Model_Bank_Application", "Bank_Application");
    }

    public Model_Requirement_Source RequirementSource() {
        return init(new Model_Requirement_Source(), "RequirementSource", "Model_Requirement_Source", "Requirement_Source");
    }

    public Model_Requirement_Source_PerGroup RequirementSourcePerGroup() {
        return init(new Model_Requirement_Source_PerGroup(), "RequirementSourcePerGroup", "Model_Requirement_Source_PerGroup", "Requirement_Source_PerGroup");
    }

    public Model_Customer_Inquiry_FollowUp CustomerInquiryFollowUp() {
        return init(new Model_Customer_Inquiry_FollowUp(), "CustomerInquiryFollowUp", "Model_Customer_Inquiry_FollowUp", "Customer_Inquiry_FollowUp");
    }

    public Model_Sales_Commitment_Master SalesCommitmentMaster() {
        return init(new Model_Sales_Commitment_Master(), "SalesCommitmentMaster", "Model_Sales_Commitment_Master", "Sales_Commitment_Master");
    }

    public Model_Sales_Commitment_Detail SalesCommitmentDetail() {
        return init(new Model_Sales_Commitment_Detail(), "SalesCommitmentDetail", "Model_Sales_Commitment_Detail", "Sales_Commitment_Detail");
    }

    public Model_Vehicle_Release_Master VehicleReleaseMaster() {
        return init(new Model_Vehicle_Release_Master(), "VehicleReleaseMaster", "Model_Vehicle_Release_Master", "Vehicle_Release_Master");
    }

    public Model_Vsp_Master VspMaster() {
        return init(new Model_Vsp_Master(), "VspMaster", "Model_Vsp_Master", "Vsp_Master");
    }

    public Model_Sales_Reservation_Master Sales_Reservation_Master() {
        return init(new Model_Sales_Reservation_Master(), "Sales_Reservation_Master", "Model_Sales_Reservation_Master", "Sales_Reservation_Master");
    }

    public Model_Sales_Reservation_Detail Sales_Reservation_Detail() {
        return init(new Model_Sales_Reservation_Detail(), "Sales_Reservation_Detail", "Model_Sales_Reservation_Detail", "Sales_Reservation_Detail");
    }

    private <T extends Model> T init(T foModel, String fsName, String fsXML, String fsTable) {
        if (poGRider == null) {
            System.err.println("SalesModels." + fsName + ": Application driver is not set.");
            return null;
        }
        foModel.setApplicationDriver(poGRider);
        foModel.setXML(fsXML);
        foModel.setTableName(fsTable);
        foModel.initialize();
        return foModel;
    }
}
