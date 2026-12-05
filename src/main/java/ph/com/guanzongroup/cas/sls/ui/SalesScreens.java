package ph.com.guanzongroup.cas.sls.ui;

import java.util.ArrayList;
import java.util.List;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenAction;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;

/**
 * The sales screens cas-app opens, by the integsys menu objects
 * (xxxSysMenuOthers.sObjectNm) of the screens they replace (General): sales
 * inquiry and reservation (entry, confirmation, history), customer inquiry
 * follow-up, bank application, promos, giveaways, and the sales parameters
 * (salesman, sales agent, inquiry sources, requirement sources). The inquiry
 * and reservation FXML keep integsys' names (..._MonarchFood).
 */
public class SalesScreens implements ScreenProvider {

    private static final String INTEGSYS = "ph.com.guanzongroup.integsys.views.";
    private static final String FXML = "/ph/com/guanzongroup/cas/sls/ui/";

    //the buttons user access can allow or deny; each screen hides the denied ones with
    //ScreenAccess in initialize(). Keep the keys the same in both places.
    static final ScreenAction NEW = ScreenAction.of("NEW", "New");
    static final ScreenAction UPDATE = ScreenAction.of("UPDATE", "Update");
    static final ScreenAction CONFIRM = ScreenAction.of("CONFIRM", "Confirm");
    static final ScreenAction APPROVE = ScreenAction.of("APPROVE", "Approve");
    static final ScreenAction DISAPPROVE = ScreenAction.of("DISAPPROVE", "Disapprove");
    static final ScreenAction RETURN = ScreenAction.of("RETURN", "Return");
    static final ScreenAction VOID = ScreenAction.of("VOID", "Void");
    static final ScreenAction CANCEL = ScreenAction.of("CANCEL", "Cancel");
    static final ScreenAction ACTIVATE = ScreenAction.of("ACTIVATE", "Activate");
    static final ScreenAction DEACTIVATE = ScreenAction.of("DEACTIVATE", "Deactivate");
    static final ScreenAction ATTACH = ScreenAction.of("ATTACH", "Add / remove attachments");

    @Override
    public String getModule() {
        return "cas-sls";
    }

    private static ScreenEntry screen(Class<? extends ph.com.guanzongroup.appdriver.agent.screen.ScreenInterface> foController, String fsFxml) {
        return ScreenEntry.of(foController, FXML + fsFxml + ".fxml", INTEGSYS + foController.getSimpleName());
    }

    /**
     * An industry's screen (integsys had one per industry): registered under the integsys menu object of each
     * industry given, e.g. SalesInquiry_Entry + SPCar / SPMC (the two copies were the same screen).
     */
    private static ScreenEntry industry(Class<? extends ph.com.guanzongroup.appdriver.agent.screen.ScreenInterface> foController,
            String fsBase, String... faIndustries) {
        String[] laKeys = new String[faIndustries.length];
        for (int lnCtr = 0; lnCtr < faIndustries.length; lnCtr++) {
            laKeys[lnCtr] = INTEGSYS + fsBase + faIndustries[lnCtr] + "Controller";
        }
        return ScreenEntry.of(foController, FXML + foController.getSimpleName().replace("Controller", "") + ".fxml", laKeys);
    }

    @Override
    public List<ScreenEntry> getScreens() {
        List<ScreenEntry> laScreens = new ArrayList<>();
        //sales inquiry (General = integsys Monarch Food; LP's copies were the same screens)
        laScreens.add(industry(SalesInquiry_EntryMonarchFoodController.class, "SalesInquiry_Entry", "MonarchFood", "LP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesInquiry_ConfirmationMonarchFoodController.class, "SalesInquiry_Confirmation", "MonarchFood", "LP")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(industry(SalesInquiry_HistoryMonarchFoodController.class, "SalesInquiry_History", "MonarchFood", "LP"));
        //sales reservation
        laScreens.add(industry(SalesReservation_EntryMonarchFoodController.class, "SalesReservation_Entry", "MonarchFood", "LP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_ConfirmationMonarchFoodController.class, "SalesReservation_Confirmation", "MonarchFood", "LP")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(industry(SalesReservation_HistoryMonarchFoodController.class, "SalesReservation_History", "MonarchFood", "LP", "SPCar", "SPMC"));
        //the industries' sales inquiry / reservation screens and the Car / MC sales commitment (integsys copies;
        //twins that were the same screen share one: SP Car + SP MC, MP + Appliances)
        laScreens.add(industry(SalesInquiry_EntrySPCarController.class, "SalesInquiry_Entry", "SPCar", "SPMC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesInquiry_ConfirmationSPCarController.class, "SalesInquiry_Confirmation", "SPCar", "SPMC")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(industry(SalesInquiry_HistorySPCarController.class, "SalesInquiry_History", "SPCar", "SPMC"));
        laScreens.add(industry(SalesInquiry_EntryMPController.class, "SalesInquiry_Entry", "MP", "Appliances")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesInquiry_ConfirmationMPController.class, "SalesInquiry_Confirmation", "MP", "Appliances")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(industry(SalesInquiry_HistoryMPController.class, "SalesInquiry_History", "MP", "Appliances"));
        laScreens.add(industry(SalesInquiry_EntryCarController.class, "SalesInquiry_Entry", "Car")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesInquiry_ConfirmationCarController.class, "SalesInquiry_Confirmation", "Car")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(industry(SalesInquiry_HistoryCarController.class, "SalesInquiry_History", "Car"));
        laScreens.add(industry(SalesInquiry_EntryMCController.class, "SalesInquiry_Entry", "MC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesInquiry_ConfirmationMCController.class, "SalesInquiry_Confirmation", "MC")
                .withActions(UPDATE, CONFIRM, VOID));
        laScreens.add(industry(SalesInquiry_HistoryMCController.class, "SalesInquiry_History", "MC"));
        laScreens.add(industry(SalesReservation_EntrySPCarController.class, "SalesReservation_Entry", "SPCar", "SPMC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_EntryMPController.class, "SalesReservation_Entry", "MP")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_EntryAppliancesController.class, "SalesReservation_Entry", "Appliances")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_EntryCarController.class, "SalesReservation_Entry", "Car")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_EntryMCController.class, "SalesReservation_Entry", "MC")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(industry(SalesReservation_ConfirmationSPCarController.class, "SalesReservation_Confirmation", "SPCar", "SPMC")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(industry(SalesReservation_ConfirmationMPController.class, "SalesReservation_Confirmation", "MP", "Appliances")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(industry(SalesReservation_ConfirmationCarController.class, "SalesReservation_Confirmation", "Car")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(industry(SalesReservation_ConfirmationMCController.class, "SalesReservation_Confirmation", "MC")
                .withActions(UPDATE, CONFIRM, RETURN, VOID));
        laScreens.add(industry(SalesReservation_HistoryMPController.class, "SalesReservation_History", "MP", "Appliances"));
        laScreens.add(industry(SalesReservation_HistoryCarController.class, "SalesReservation_History", "Car", "MC"));
        laScreens.add(industry(SalesCommitment_EntryCarController.class, "SalesCommitment_Entry", "Car")
                .withActions(NEW, UPDATE, CANCEL));
        laScreens.add(industry(SalesCommitment_ApprovalCarController.class, "SalesCommitment_Approval", "Car")
                .withActions(UPDATE, APPROVE, DISAPPROVE, CANCEL));
        laScreens.add(industry(SalesCommitment_HistoryCarController.class, "SalesCommitment_History", "Car"));
        laScreens.add(industry(SalesCommitment_EntryMCController.class, "SalesCommitment_Entry", "MC")
                .withActions(NEW, UPDATE, CANCEL));
        laScreens.add(industry(SalesCommitment_ApprovalMCController.class, "SalesCommitment_Approval", "MC")
                .withActions(UPDATE, APPROVE, DISAPPROVE, CANCEL));
        laScreens.add(industry(SalesCommitment_HistoryMCController.class, "SalesCommitment_History", "MC"));
        //follow-up and bank application
        laScreens.add(screen(CustomerInquiryFollowUpController.class, "CustomerInquiryFollowUp")
                .withActions(NEW, ATTACH));
        laScreens.add(screen(BankApplicationController.class, "BankApplication")
                .withActions(UPDATE, APPROVE, DISAPPROVE, CANCEL));
        //promos and giveaways
        laScreens.add(screen(PromoMaintenanceEntryController.class, "PromoMaintenanceEntry")
                .withActions(NEW, UPDATE, VOID));
        laScreens.add(screen(PromoMaintenanceListController.class, "PromoMaintenanceList")
                .withActions(NEW, UPDATE, CONFIRM, VOID));
        laScreens.add(screen(SalesGiveawaysController.class, "SalesGiveaways")
                .withActions(NEW, UPDATE, ACTIVATE, DEACTIVATE, DISAPPROVE));
        //parameters
        laScreens.add(screen(SalesmanController.class, "Salesman")
                .withActions(NEW, UPDATE, ACTIVATE, DEACTIVATE));
        laScreens.add(screen(SalesagentController.class, "Salesagent")
                .withActions(NEW, UPDATE, CONFIRM, VOID, DEACTIVATE));
        laScreens.add(screen(SalesInquirySourceController.class, "SalesInquirySource")
                .withActions(NEW, UPDATE));
        laScreens.add(screen(RequirementSourceController.class, "RequirementSource")
                .withActions(NEW, UPDATE, ACTIVATE));
        laScreens.add(screen(RequirementSourcePerGroupController.class, "RequirementSourcePerGroup")
                .withActions(NEW, UPDATE, ACTIVATE));
        return laScreens;
    }
}
