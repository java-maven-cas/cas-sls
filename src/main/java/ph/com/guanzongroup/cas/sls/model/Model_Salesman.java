/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ph.com.guanzongroup.cas.sls.model;

import java.sql.SQLException;
import java.util.Date;
import ph.com.guanzongroup.appdriver.agent.services.Model;
import ph.com.guanzongroup.appdriver.agent.services.ReferenceCache;
import ph.com.guanzongroup.appdriver.base.GuanzonException;
import ph.com.guanzongroup.appdriver.base.MiscUtil;
import ph.com.guanzongroup.appdriver.base.SQLUtil;
import ph.com.guanzongroup.appdriver.constant.EditMode;
import ph.com.guanzongroup.appdriver.constant.RecordStatus;
import ph.com.guanzongroup.cas.clt.model.Model_Client_Master;
import ph.com.guanzongroup.cas.clt.services.ClientModels;
import ph.com.guanzongroup.cas.param.model.Model_Branch;
import ph.com.guanzongroup.cas.param.services.ParamModels;
import org.json.simple.JSONObject;

/**
 *
 * @author Arsiela
 */
public class Model_Salesman extends Model {
    
    //reference objects
    Model_Client_Master poClient;
    Model_Branch poBranch;

    @Override
    public void initialize() {
        try {
            poEntity = MiscUtil.xml2ResultSet(System.getProperty("sys.default.path.metadata") + XML, getTable());

            poEntity.last();
            poEntity.moveToInsertRow();

            MiscUtil.initRowSet(poEntity);

            //assign default values
            poEntity.updateObject("dModified", SQLUtil.toDate("1900-01-01", SQLUtil.FORMAT_SHORT_DATE));
            poEntity.updateString("cRecdStat", RecordStatus.ACTIVE);
            //end - assign default values

            poEntity.insertRow();
            poEntity.moveToCurrentRow();
            poEntity.absolute(1);

            ID = "sEmployID";

            //initialize reference objects
            
            
//            end - initialize reference objects

            pnEditMode = EditMode.UNKNOWN;
        } catch (SQLException e) {
            logwrapr.severe(e.getMessage());
            System.exit(1);
        }
    }

    public JSONObject setEmployeeId(String employeeId) {
        return setValue("sEmployID", employeeId);
    }

    public String getEmployeeId() {
        return (String) getValue("sEmployID");
    }

    public JSONObject setBranchCode(String branchCode) {
        return setValue("sBranchCd", branchCode);
    }

    public String getBranchCode() {
        return (String) getValue("sBranchCd");
    }
    
    public JSONObject setLastName(String lastName) {
        return setValue("sLastName", lastName);
    }

    public String getLastName() {
        return (String) getValue("sLastName");
    }

    public JSONObject setFirstName(String firstName) {
        return setValue("sFrstName", firstName);
    }

    public String getFirstName() {
        return (String) getValue("sFrstName");
    }

    public JSONObject setMiddleName(String middleName) {
        return setValue("sMiddName", middleName);
    }

    public String getMiddleName() {
        return (String) getValue("sMiddName");
    }

    public String getFullName() {
        String lsFullName = "";
        if(getLastName() != null && !"".equals(getLastName())){
            lsFullName = getLastName();
            if(getFirstName() != null && !"".equals(getFirstName())){
                lsFullName = lsFullName + ", " + getFirstName();
            }
            if(getMiddleName() != null && !"".equals(getMiddleName())){
                lsFullName = lsFullName + " " + getMiddleName();
            }
        }
        return lsFullName.trim();
    }

    public JSONObject setRecordStatus(boolean recordStatus) {
        return setValue("cRecdStat", recordStatus ? "1" : "0");
    }

    public boolean getRecordStatus() {
        return ((String) getValue("cRecdStat")).equals("1");
    }
    
    public JSONObject setModifyingId(String modifiedBy) {
        return setValue("sModified", modifiedBy);
    }

    public String getModifyingId() {
        return (String) getValue("sModified");
    }

    public JSONObject setModifiedDate(Date modifiedDate) {
        return setValue("dModified", modifiedDate);
    }

    public Date getModifiedDate() {
        return (Date) getValue("dModified");
    }

    @Override
    public String getNextCode() {
        return "";
    }

    //reference object models
    public Model_Client_Master Client() throws SQLException, GuanzonException {
        if (poClient == null) {
            poClient = new ClientModels(poGRider).ClientMaster();
        }
        if (!"".equals((String) getValue("sEmployID"))) {
            if (poClient.getEditMode() == EditMode.READY
                    && poClient.getClientId().equals((String) getValue("sEmployID"))) {
                return poClient;
            } else {
                if (ReferenceCache.tryLoad("Client_Master", (String) getValue("sEmployID"), poClient)) {
                    return poClient;
                }
                poJSON = poClient.openRecord((String) getValue("sEmployID"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Client_Master", (String) getValue("sEmployID"), poClient);
                }

                if ("success".equals((String) poJSON.get("result"))) {
                    return poClient;
                } else {
                    poClient.initialize();
                    return poClient;
                }
            }
        } else {
            poClient.initialize();
            return poClient;
        }
    }
    
    
    public Model_Branch Branch() throws SQLException, GuanzonException {
        if (poBranch == null) {
            poBranch = new ParamModels(poGRider).Branch();
        }
        if (!"".equals((String) getValue("sBranchCd"))) {
            if (poBranch.getEditMode() == EditMode.READY
                    && poBranch.getBranchCode().equals((String) getValue("sBranchCd"))) {
                return poBranch;
            } else {
                if (ReferenceCache.tryLoad("Branch", (String) getValue("sBranchCd"), poBranch)) {
                    return poBranch;
                }
                poJSON = poBranch.openRecord((String) getValue("sBranchCd"));
                if ("success".equals((String) poJSON.get("result"))) {
                    ReferenceCache.store("Branch", (String) getValue("sBranchCd"), poBranch);
                }

                if ("success".equals((String) poJSON.get("result"))) {
                    return poBranch;
                } else {
                    poBranch.initialize();
                    return poBranch;
                }
            }
        } else {
            poBranch.initialize();
            return poBranch;
        }
    }
    //end - reference object models

}
