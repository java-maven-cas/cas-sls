package ph.com.guanzongroup.cas.sls.ui;

import java.util.ServiceLoader;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenEntry;
import ph.com.guanzongroup.appdriver.agent.screen.ScreenProvider;
import org.junit.Test;

import static org.junit.Assert.*;

public class SalesScreensTest {

    @Test
    public void providerIsRegistered() {
        boolean found = false;
        for (ScreenProvider provider : ServiceLoader.load(ScreenProvider.class)) {
            found |= provider instanceof SalesScreens;
        }
        assertTrue(found);
    }

    @Test
    public void everyScreenHasItsFxml() {
        SalesScreens screens = new SalesScreens();
        assertEquals("cas-sls", screens.getModule());
        assertEquals(45, screens.getScreens().size()); //16 General + 29 industry
        for (ScreenEntry entry : screens.getScreens()) {
            assertNotNull(entry.getFxml(), SalesScreens.class.getResource(entry.getFxml()));
            assertTrue(entry.getKeys().toString(), entry.getKeys().stream().anyMatch(k -> k.startsWith("ph.com.guanzongroup.integsys.views.")));
        }
    }

    @Test
    public void stylesArePackaged() {
        assertNotNull(SalesScreens.class.getResource("/ph/com/guanzongroup/cas/sls/css/StyleSheet.css"));
        assertNotNull(SalesScreens.class.getResource("/ph/com/guanzongroup/cas/sls/css/Tables.css"));
    }

    @Test
    public void actionsMatchWhatTheScreensHide() throws Exception {
        //the keys declared for user access are the ones each screen passes to ScreenAccess
        java.io.File loDir = new java.io.File(System.getProperty("sls.src", "src/main/java"), "ph/com/guanzongroup/cas/sls/ui");
        org.junit.Assume.assumeTrue("sources not found from " + new java.io.File(".").getAbsolutePath(), loDir.isDirectory());
        for (ScreenEntry entry : new SalesScreens().getScreens()) {
            String lsSource = new String(java.nio.file.Files.readAllBytes(
                    new java.io.File(loDir, entry.getControllerClass().getSimpleName() + ".java").toPath()), "UTF-8");
            java.util.Set<String> laDeclared = new java.util.TreeSet<>();
            for (ph.com.guanzongroup.appdriver.agent.screen.ScreenAction action : entry.getActions()) {
                laDeclared.add(action.getKey());
            }
            java.util.Set<String> laUsed = new java.util.TreeSet<>();
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("\\.action\\(\"([A-Z]+)\"").matcher(lsSource);
            while (m.find()) {
                laUsed.add(m.group(1));
            }
            assertEquals(entry.getControllerClass().getSimpleName(), laDeclared, laUsed);
        }
    }

    @Test
    public void everyIndustryMenuObjectOpensOneScreen() {
        //integsys had a sales inquiry / reservation copy per industry and a Car / MC sales commitment
        java.util.Map<String, ScreenEntry> laKeys = new java.util.HashMap<>();
        for (ScreenEntry entry : new SalesScreens().getScreens()) {
            for (String lsKey : entry.getKeys()) {
                assertNull("key twice: " + lsKey, laKeys.put(lsKey, entry));
            }
        }
        String[] laIndustries = {"MonarchFood", "LP", "SPCar", "SPMC", "MP", "Appliances", "Car", "MC"};
        for (String lsScreen : new String[]{"SalesInquiry_Entry", "SalesInquiry_Confirmation", "SalesInquiry_History",
            "SalesReservation_Entry", "SalesReservation_Confirmation", "SalesReservation_History"}) {
            for (String lsIndustry : laIndustries) {
                assertNotNull(lsScreen + lsIndustry, laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry + "Controller"));
            }
        }
        for (String lsScreen : new String[]{"SalesCommitment_Entry", "SalesCommitment_Approval", "SalesCommitment_History"}) {
            for (String lsIndustry : new String[]{"Car", "MC"}) {
                ScreenEntry loEntry = laKeys.get("ph.com.guanzongroup.integsys.views." + lsScreen + lsIndustry + "Controller");
                assertNotNull(lsScreen + lsIndustry, loEntry);
                assertEquals(lsScreen + lsIndustry + "Controller", loEntry.getControllerClass().getSimpleName());
            }
        }
    }

    @Test
    public void popUpsArePackaged() {
        for (String lsFxml : new String[]{"child/APList", "child/APStatus"}) {
            assertNotNull(lsFxml, SalesScreens.class.getResource("/ph/com/guanzongroup/cas/sls/ui/" + lsFxml + ".fxml"));
        }
    }
}
