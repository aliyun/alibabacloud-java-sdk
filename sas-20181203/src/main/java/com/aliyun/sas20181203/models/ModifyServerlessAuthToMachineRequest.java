// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyServerlessAuthToMachineRequest extends TeaModel {
    /**
     * <p>The query conditions for applications.</p>
     * 
     * <strong>example:</strong>
     * <p>**7ad7e3a</p>
     */
    @NameInMap("AppCriteria")
    public String appCriteria;

    /**
     * <p>The instance type. Valid values:</p>
     * <ul>
     * <li><strong>SERVERLESS</strong>: Serverless asset.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SERVERLESS</p>
     */
    @NameInMap("AuthItem")
    public String authItem;

    /**
     * <p>Specifies whether to enable auto-binding. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: disabled.</li>
     * <li><strong>1</strong>: enabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoBind")
    public Integer autoBind;

    /**
     * <p>A value of true indicates that the pay-as-you-go and Serverless modules are automatically enabled before binding. This may incur fees and requires customer confirmation. In FUNCTION mode, enabling may be triggered even if there are no pods, as long as valid function bindings exist. Other modes require valid assets to be bound. Unbinding only does not trigger enabling. If this parameter is not specified or is set to false, the original behavior is maintained. This parameter cannot be used together with PreBind=1. If ServerlessOpening is returned, retry the binding later.</p>
     */
    @NameInMap("AutoOpenServerless")
    public Boolean autoOpenServerless;

    /**
     * <p>Specifies whether to bind all assets. Default value: <strong>false</strong>. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: yes.</li>
     * <li><strong>false</strong>: no.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("BindAll")
    public Boolean bindAll;

    /**
     * <p>The list of application IDs to bind.</p>
     * <blockquote>
     * <p>You can obtain the application IDs by calling the <a href="~~ListMachineApps~~">ListMachineApps</a> operation.</p>
     * </blockquote>
     */
    @NameInMap("BindAppList")
    public java.util.List<String> bindAppList;

    /**
     * <p>The asset type to operate. Valid values:</p>
     * <ul>
     * <li><strong>INSTANCE</strong>: instance.</li>
     * <li><strong>APP</strong>: application.</li>
     * </ul>
     * <p>This parameter is required when you manage Serverless asset authorizations.</p>
     * 
     * <strong>example:</strong>
     * <p>APP</p>
     */
    @NameInMap("BindAssetType")
    public String bindAssetType;

    /**
     * <p>Specifies the MicroSandbox template IDs for TEMPLATE mode or the Function Compute (FC) function IDs of the current account for FUNCTION mode. Each ID can be up to 64 characters in length. You can bind a function even if it has no running instances. Subsequent instances inherit the authorization based on the AutoBind rule.</p>
     */
    @NameInMap("BindTemplateIdList")
    public java.util.List<String> bindTemplateIdList;

    /**
     * <p>The list of asset UUIDs to bind.</p>
     */
    @NameInMap("BindUuidList")
    public java.util.List<String> bindUuidList;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You must use different tokens for different requests. The token can contain only ASCII characters and cannot exceed 64 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>02fb3da4-130e-11e9-8e44-0016e04115b</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies the conditions for searching assets. This parameter is in JSON format. Pay attention to the case sensitivity when entering the parameter.</p>
     * <blockquote>
     * <p>You can search for assets by using conditions such as the instance ID, instance name, VPC ID, region, and public IP address. You can call the <a href="~~DescribeCriteria~~">DescribeCriteria</a> operation to query the supported search conditions.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;name&quot;:&quot;vulStatus&quot;,&quot;value&quot;:&quot;YES&quot;,&quot;logicalExp&quot;:&quot;AND&quot;}]</p>
     */
    @NameInMap("Criteria")
    public String criteria;

    /**
     * <p>Specifies whether to only precheck the request. Valid values: true: only prechecks the request and does not perform the actual operation. false: performs the actual operation.</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>Specifies the logical relationship among multiple search conditions. Valid values:</p>
     * <ul>
     * <li><strong>OR</strong>: indicates the logical <strong>OR</strong> relationship among multiple conditions.</li>
     * <li><strong>AND</strong>: indicates the logical <strong>AND</strong> relationship among multiple conditions.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>OR</p>
     */
    @NameInMap("LogicalExp")
    public String logicalExp;

    /**
     * <p>The NTM version code for pre-binding.</p>
     * 
     * <strong>example:</strong>
     * <p>level2</p>
     */
    @NameInMap("NtmVersion")
    public String ntmVersion;

    /**
     * <p>Specifies whether to perform a pre-bind operation. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: no.</li>
     * <li><strong>1</strong>: yes.</li>
     * </ul>
     * <blockquote>
     * <p>After pre-binding is enabled, the system automatically binds the corresponding version of authorizations to the specified server after the purchase is completed.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PreBind")
    public Integer preBind;

    /**
     * <p>The ID of the pre-bind order.</p>
     * 
     * <strong>example:</strong>
     * <p>233016**0482</p>
     */
    @NameInMap("PreBindOrderId")
    public Long preBindOrderId;

    /**
     * <p>The UID of the associated resource directory.</p>
     * 
     * <strong>example:</strong>
     * <p>123456</p>
     */
    @NameInMap("ResourceDirectoryUid")
    public Long resourceDirectoryUid;

    /**
     * <p>The list of application IDs to unbind.</p>
     * <blockquote>
     * <p>You can obtain the application IDs by calling the <a href="~~ListMachineApps~~">ListMachineApps</a> operation.</p>
     * </blockquote>
     */
    @NameInMap("UnBindAppList")
    public java.util.List<String> unBindAppList;

    /**
     * <p>Specifies the MicroSandbox template IDs to unbind and deactivate the corresponding continuous binding rules when BindAssetType is set to TEMPLATE. For FUNCTION mode, specifies the FC function IDs of the current customer. Each ID can be up to 64 characters in length. This unbinds the matched pods and stops subsequent authorization inheritance.</p>
     */
    @NameInMap("UnBindTemplateIdList")
    public java.util.List<String> unBindTemplateIdList;

    /**
     * <p>The list of asset UUIDs to unbind.</p>
     */
    @NameInMap("UnBindUuidList")
    public java.util.List<String> unBindUuidList;

    public static ModifyServerlessAuthToMachineRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyServerlessAuthToMachineRequest self = new ModifyServerlessAuthToMachineRequest();
        return TeaModel.build(map, self);
    }

    public ModifyServerlessAuthToMachineRequest setAppCriteria(String appCriteria) {
        this.appCriteria = appCriteria;
        return this;
    }
    public String getAppCriteria() {
        return this.appCriteria;
    }

    public ModifyServerlessAuthToMachineRequest setAuthItem(String authItem) {
        this.authItem = authItem;
        return this;
    }
    public String getAuthItem() {
        return this.authItem;
    }

    public ModifyServerlessAuthToMachineRequest setAutoBind(Integer autoBind) {
        this.autoBind = autoBind;
        return this;
    }
    public Integer getAutoBind() {
        return this.autoBind;
    }

    public ModifyServerlessAuthToMachineRequest setAutoOpenServerless(Boolean autoOpenServerless) {
        this.autoOpenServerless = autoOpenServerless;
        return this;
    }
    public Boolean getAutoOpenServerless() {
        return this.autoOpenServerless;
    }

    public ModifyServerlessAuthToMachineRequest setBindAll(Boolean bindAll) {
        this.bindAll = bindAll;
        return this;
    }
    public Boolean getBindAll() {
        return this.bindAll;
    }

    public ModifyServerlessAuthToMachineRequest setBindAppList(java.util.List<String> bindAppList) {
        this.bindAppList = bindAppList;
        return this;
    }
    public java.util.List<String> getBindAppList() {
        return this.bindAppList;
    }

    public ModifyServerlessAuthToMachineRequest setBindAssetType(String bindAssetType) {
        this.bindAssetType = bindAssetType;
        return this;
    }
    public String getBindAssetType() {
        return this.bindAssetType;
    }

    public ModifyServerlessAuthToMachineRequest setBindTemplateIdList(java.util.List<String> bindTemplateIdList) {
        this.bindTemplateIdList = bindTemplateIdList;
        return this;
    }
    public java.util.List<String> getBindTemplateIdList() {
        return this.bindTemplateIdList;
    }

    public ModifyServerlessAuthToMachineRequest setBindUuidList(java.util.List<String> bindUuidList) {
        this.bindUuidList = bindUuidList;
        return this;
    }
    public java.util.List<String> getBindUuidList() {
        return this.bindUuidList;
    }

    public ModifyServerlessAuthToMachineRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ModifyServerlessAuthToMachineRequest setCriteria(String criteria) {
        this.criteria = criteria;
        return this;
    }
    public String getCriteria() {
        return this.criteria;
    }

    public ModifyServerlessAuthToMachineRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public ModifyServerlessAuthToMachineRequest setLogicalExp(String logicalExp) {
        this.logicalExp = logicalExp;
        return this;
    }
    public String getLogicalExp() {
        return this.logicalExp;
    }

    public ModifyServerlessAuthToMachineRequest setNtmVersion(String ntmVersion) {
        this.ntmVersion = ntmVersion;
        return this;
    }
    public String getNtmVersion() {
        return this.ntmVersion;
    }

    public ModifyServerlessAuthToMachineRequest setPreBind(Integer preBind) {
        this.preBind = preBind;
        return this;
    }
    public Integer getPreBind() {
        return this.preBind;
    }

    public ModifyServerlessAuthToMachineRequest setPreBindOrderId(Long preBindOrderId) {
        this.preBindOrderId = preBindOrderId;
        return this;
    }
    public Long getPreBindOrderId() {
        return this.preBindOrderId;
    }

    public ModifyServerlessAuthToMachineRequest setResourceDirectoryUid(Long resourceDirectoryUid) {
        this.resourceDirectoryUid = resourceDirectoryUid;
        return this;
    }
    public Long getResourceDirectoryUid() {
        return this.resourceDirectoryUid;
    }

    public ModifyServerlessAuthToMachineRequest setUnBindAppList(java.util.List<String> unBindAppList) {
        this.unBindAppList = unBindAppList;
        return this;
    }
    public java.util.List<String> getUnBindAppList() {
        return this.unBindAppList;
    }

    public ModifyServerlessAuthToMachineRequest setUnBindTemplateIdList(java.util.List<String> unBindTemplateIdList) {
        this.unBindTemplateIdList = unBindTemplateIdList;
        return this;
    }
    public java.util.List<String> getUnBindTemplateIdList() {
        return this.unBindTemplateIdList;
    }

    public ModifyServerlessAuthToMachineRequest setUnBindUuidList(java.util.List<String> unBindUuidList) {
        this.unBindUuidList = unBindUuidList;
        return this;
    }
    public java.util.List<String> getUnBindUuidList() {
        return this.unBindUuidList;
    }

}
