// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class AppInstanceProfile extends TeaModel {
    /**
     * <p>The application type code. For example, PC_WebSite indicates a PC website.</p>
     * 
     * <strong>example:</strong>
     * <p>PC_WebSite</p>
     */
    @NameInMap("ApplicationType")
    public String applicationType;

    /**
     * <p>The display name of the application type.</p>
     * 
     * <strong>example:</strong>
     * <p>PC website</p>
     */
    @NameInMap("ApplicationTypeText")
    public String applicationTypeText;

    /**
     * <p>The business identifier of the application instance.</p>
     * 
     * <strong>example:</strong>
     * <p>WS_SITE_1</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The audit status.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CaseAuditStatus")
    public String caseAuditStatus;

    /**
     * <p>The listing status.</p>
     * 
     * <strong>example:</strong>
     * <p>online</p>
     */
    @NameInMap("CaseShelfStatus")
    public String caseShelfStatus;

    /**
     * <p>The ID of the ChatBI BuildSchemaIndex asynchronous task.</p>
     * 
     * <strong>example:</strong>
     * <p>task-1</p>
     */
    @NameInMap("ChatbiTaskId")
    public String chatbiTaskId;

    /**
     * <p>The status of the ChatBI BuildSchemaIndex task. Valid values: running, finish, and failed.</p>
     * 
     * <strong>example:</strong>
     * <p>finish</p>
     */
    @NameInMap("ChatbiTaskStatus")
    public String chatbiTaskStatus;

    /**
     * <p>The commodity code of the order.</p>
     * 
     * <strong>example:</strong>
     * <p>domain_website_public_cn</p>
     */
    @NameInMap("CommodityCode")
    public String commodityCode;

    /**
     * <p>The customer service contact information or instructions.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:support@example.com">support@example.com</a></p>
     */
    @NameInMap("CustomerService")
    public String customerService;

    /**
     * <p>The deployment area code of the application.</p>
     * 
     * <strong>example:</strong>
     * <p>HongKong</p>
     */
    @NameInMap("DeployArea")
    public String deployArea;

    /**
     * <p>The ICP filing number of the bound custom domain name. Multiple ICP filing numbers are separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p>京ICP备12345678号-1</p>
     */
    @NameInMap("IcpbaNo")
    public String icpbaNo;

    /**
     * <p>The independent server information. This information is calculated in real time by DescribeAppInstance and ListAppInstances in default mode, and is not populated in the lightweight list for content creation.</p>
     */
    @NameInMap("IndependentDeployment")
    public AppInstanceProfileIndependentDeployment independentDeployment;

    /**
     * <p>The ID of the associated Lingxiao instance.</p>
     * 
     * <strong>example:</strong>
     * <p>lx-1</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>Specifies whether the current user is included in the canary release whitelist for the ChatBI feature.</p>
     */
    @NameInMap("OpenChatBi")
    public Boolean openChatBi;

    /**
     * <p>The order time in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-17 10:30:00</p>
     */
    @NameInMap("OrdTime")
    public String ordTime;

    /**
     * <p>The order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>order-1</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The payment time in the yyyy-MM-dd HH:mm:ss format.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-17 10:35:00</p>
     */
    @NameInMap("PayTime")
    public String payTime;

    /**
     * <p>The URL used to access the application preview page.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/preview">https://example.com/preview</a></p>
     */
    @NameInMap("PreviewUrl")
    public String previewUrl;

    /**
     * <p>The current product edition of the instance. This field is optional. Valid values: YUNQI_NATIVE and WXZ_1_0. This field is different from the SiteVersion field of the subscription plan.</p>
     * 
     * <strong>example:</strong>
     * <p>YUNQI_NATIVE</p>
     */
    @NameInMap("ProductEdition")
    public String productEdition;

    /**
     * <p>The revision number used for concurrent updates of the product edition. This field is optional. The partner details return 0 for null values.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("ProductEditionRevision")
    public Long productEditionRevision;

    /**
     * <p>The SEO site configuration identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>seo-site-1</p>
     */
    @NameInMap("SeoSite")
    public String seoSite;

    /**
     * <p>The switch for the share rendering watermark. Valid values: 1: Enabled. 0: Disabled. This field is empty if not configured.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ShareRenderWatermark")
    public String shareRenderWatermark;

    /**
     * <p>The direct logon URL of the native site. This field is optional when the site is not deployed, not bound, or unavailable for external queries.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://site.example.com/login">https://site.example.com/login</a></p>
     */
    @NameInMap("SiteAccessUrl")
    public String siteAccessUrl;

    /**
     * <p>The brand configuration of the bound native site. This field is optional when the site is not deployed or unavailable for external queries.</p>
     */
    @NameInMap("SiteBrand")
    public AppInstanceProfileSiteBrand siteBrand;

    /**
     * <p>The site version code.</p>
     * 
     * <strong>example:</strong>
     * <p>Max_Edition</p>
     */
    @NameInMap("SiteVersion")
    public String siteVersion;

    /**
     * <p>The display name of the site version, including the deployment area.</p>
     * 
     * <strong>example:</strong>
     * <p>Flagship Edition [Hong Kong]</p>
     */
    @NameInMap("SiteVersionText")
    public String siteVersionText;

    /**
     * <p>The creation or synchronization source identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>MARKET_CLOUD_DREAM</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The ETag identifier of the current application template.</p>
     * 
     * <strong>example:</strong>
     * <p>etag-1</p>
     */
    @NameInMap("TemplateEtag")
    public String templateEtag;

    /**
     * <p>The ID of the template used by the current application.</p>
     * 
     * <strong>example:</strong>
     * <p>tpl-1</p>
     */
    @NameInMap("TemplateId")
    public String templateId;

    /**
     * <p>The upgrade status of the instance. Valid values: DOING: Upgrading. SUCC: Upgrade succeeded. FAIL: Upgrade failed.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCC</p>
     */
    @NameInMap("UpgradeStatus")
    public String upgradeStatus;

    public static AppInstanceProfile build(java.util.Map<String, ?> map) throws Exception {
        AppInstanceProfile self = new AppInstanceProfile();
        return TeaModel.build(map, self);
    }

    public AppInstanceProfile setApplicationType(String applicationType) {
        this.applicationType = applicationType;
        return this;
    }
    public String getApplicationType() {
        return this.applicationType;
    }

    public AppInstanceProfile setApplicationTypeText(String applicationTypeText) {
        this.applicationTypeText = applicationTypeText;
        return this;
    }
    public String getApplicationTypeText() {
        return this.applicationTypeText;
    }

    public AppInstanceProfile setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public AppInstanceProfile setCaseAuditStatus(String caseAuditStatus) {
        this.caseAuditStatus = caseAuditStatus;
        return this;
    }
    public String getCaseAuditStatus() {
        return this.caseAuditStatus;
    }

    public AppInstanceProfile setCaseShelfStatus(String caseShelfStatus) {
        this.caseShelfStatus = caseShelfStatus;
        return this;
    }
    public String getCaseShelfStatus() {
        return this.caseShelfStatus;
    }

    public AppInstanceProfile setChatbiTaskId(String chatbiTaskId) {
        this.chatbiTaskId = chatbiTaskId;
        return this;
    }
    public String getChatbiTaskId() {
        return this.chatbiTaskId;
    }

    public AppInstanceProfile setChatbiTaskStatus(String chatbiTaskStatus) {
        this.chatbiTaskStatus = chatbiTaskStatus;
        return this;
    }
    public String getChatbiTaskStatus() {
        return this.chatbiTaskStatus;
    }

    public AppInstanceProfile setCommodityCode(String commodityCode) {
        this.commodityCode = commodityCode;
        return this;
    }
    public String getCommodityCode() {
        return this.commodityCode;
    }

    public AppInstanceProfile setCustomerService(String customerService) {
        this.customerService = customerService;
        return this;
    }
    public String getCustomerService() {
        return this.customerService;
    }

    public AppInstanceProfile setDeployArea(String deployArea) {
        this.deployArea = deployArea;
        return this;
    }
    public String getDeployArea() {
        return this.deployArea;
    }

    public AppInstanceProfile setIcpbaNo(String icpbaNo) {
        this.icpbaNo = icpbaNo;
        return this;
    }
    public String getIcpbaNo() {
        return this.icpbaNo;
    }

    public AppInstanceProfile setIndependentDeployment(AppInstanceProfileIndependentDeployment independentDeployment) {
        this.independentDeployment = independentDeployment;
        return this;
    }
    public AppInstanceProfileIndependentDeployment getIndependentDeployment() {
        return this.independentDeployment;
    }

    public AppInstanceProfile setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public AppInstanceProfile setOpenChatBi(Boolean openChatBi) {
        this.openChatBi = openChatBi;
        return this;
    }
    public Boolean getOpenChatBi() {
        return this.openChatBi;
    }

    public AppInstanceProfile setOrdTime(String ordTime) {
        this.ordTime = ordTime;
        return this;
    }
    public String getOrdTime() {
        return this.ordTime;
    }

    public AppInstanceProfile setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public AppInstanceProfile setPayTime(String payTime) {
        this.payTime = payTime;
        return this;
    }
    public String getPayTime() {
        return this.payTime;
    }

    public AppInstanceProfile setPreviewUrl(String previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }
    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public AppInstanceProfile setProductEdition(String productEdition) {
        this.productEdition = productEdition;
        return this;
    }
    public String getProductEdition() {
        return this.productEdition;
    }

    public AppInstanceProfile setProductEditionRevision(Long productEditionRevision) {
        this.productEditionRevision = productEditionRevision;
        return this;
    }
    public Long getProductEditionRevision() {
        return this.productEditionRevision;
    }

    public AppInstanceProfile setSeoSite(String seoSite) {
        this.seoSite = seoSite;
        return this;
    }
    public String getSeoSite() {
        return this.seoSite;
    }

    public AppInstanceProfile setShareRenderWatermark(String shareRenderWatermark) {
        this.shareRenderWatermark = shareRenderWatermark;
        return this;
    }
    public String getShareRenderWatermark() {
        return this.shareRenderWatermark;
    }

    public AppInstanceProfile setSiteAccessUrl(String siteAccessUrl) {
        this.siteAccessUrl = siteAccessUrl;
        return this;
    }
    public String getSiteAccessUrl() {
        return this.siteAccessUrl;
    }

    public AppInstanceProfile setSiteBrand(AppInstanceProfileSiteBrand siteBrand) {
        this.siteBrand = siteBrand;
        return this;
    }
    public AppInstanceProfileSiteBrand getSiteBrand() {
        return this.siteBrand;
    }

    public AppInstanceProfile setSiteVersion(String siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public String getSiteVersion() {
        return this.siteVersion;
    }

    public AppInstanceProfile setSiteVersionText(String siteVersionText) {
        this.siteVersionText = siteVersionText;
        return this;
    }
    public String getSiteVersionText() {
        return this.siteVersionText;
    }

    public AppInstanceProfile setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public AppInstanceProfile setTemplateEtag(String templateEtag) {
        this.templateEtag = templateEtag;
        return this;
    }
    public String getTemplateEtag() {
        return this.templateEtag;
    }

    public AppInstanceProfile setTemplateId(String templateId) {
        this.templateId = templateId;
        return this;
    }
    public String getTemplateId() {
        return this.templateId;
    }

    public AppInstanceProfile setUpgradeStatus(String upgradeStatus) {
        this.upgradeStatus = upgradeStatus;
        return this;
    }
    public String getUpgradeStatus() {
        return this.upgradeStatus;
    }

    public static class AppInstanceProfileIndependentDeployment extends TeaModel {
        /**
         * <p>Specifies whether a retry is allowed after the independent server fails to be enabled.</p>
         */
        @NameInMap("CanRetry")
        public Boolean canRetry;

        /**
         * <p>The deployment area code of the independent server.</p>
         * 
         * <strong>example:</strong>
         * <p>HongKong</p>
         */
        @NameInMap("DeployArea")
        public String deployArea;

        /**
         * <p>The DNS record type used when binding a domain name to the independent IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        @NameInMap("DnsRecordType")
        public String dnsRecordType;

        /**
         * <p>The eligibility status of the independent server. Valid values: UPGRADE_REQUIRED: A version upgrade is required. AVAILABLE: The feature can be enabled. UNAVAILABLE: The feature is currently unavailable.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("Eligibility")
        public String eligibility;

        /**
         * <p>The status of the independent server. Valid values: NOT_ENABLED: Not enabled. ENABLING: Enabling. ACTIVE: Enabled. FAILED: Enabling failed.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("EnableStatus")
        public String enableStatus;

        /**
         * <p>The independent IP address assigned after the independent server is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>203.0.113.10</p>
         */
        @NameInMap("IndependentIp")
        public String independentIp;

        /**
         * <p>The unified display specification of the independent server, which does not represent the real-time resource usage of the container.</p>
         * 
         * <strong>example:</strong>
         * <p>2 vCPUs and 2 GB memory</p>
         */
        @NameInMap("ServerSpec")
        public String serverSpec;

        /**
         * <p>The ID of the task to enable the independent server.</p>
         * 
         * <strong>example:</strong>
         * <p>17</p>
         */
        @NameInMap("TaskId")
        public Long taskId;

        public static AppInstanceProfileIndependentDeployment build(java.util.Map<String, ?> map) throws Exception {
            AppInstanceProfileIndependentDeployment self = new AppInstanceProfileIndependentDeployment();
            return TeaModel.build(map, self);
        }

        public AppInstanceProfileIndependentDeployment setCanRetry(Boolean canRetry) {
            this.canRetry = canRetry;
            return this;
        }
        public Boolean getCanRetry() {
            return this.canRetry;
        }

        public AppInstanceProfileIndependentDeployment setDeployArea(String deployArea) {
            this.deployArea = deployArea;
            return this;
        }
        public String getDeployArea() {
            return this.deployArea;
        }

        public AppInstanceProfileIndependentDeployment setDnsRecordType(String dnsRecordType) {
            this.dnsRecordType = dnsRecordType;
            return this;
        }
        public String getDnsRecordType() {
            return this.dnsRecordType;
        }

        public AppInstanceProfileIndependentDeployment setEligibility(String eligibility) {
            this.eligibility = eligibility;
            return this;
        }
        public String getEligibility() {
            return this.eligibility;
        }

        public AppInstanceProfileIndependentDeployment setEnableStatus(String enableStatus) {
            this.enableStatus = enableStatus;
            return this;
        }
        public String getEnableStatus() {
            return this.enableStatus;
        }

        public AppInstanceProfileIndependentDeployment setIndependentIp(String independentIp) {
            this.independentIp = independentIp;
            return this;
        }
        public String getIndependentIp() {
            return this.independentIp;
        }

        public AppInstanceProfileIndependentDeployment setServerSpec(String serverSpec) {
            this.serverSpec = serverSpec;
            return this;
        }
        public String getServerSpec() {
            return this.serverSpec;
        }

        public AppInstanceProfileIndependentDeployment setTaskId(Long taskId) {
            this.taskId = taskId;
            return this;
        }
        public Long getTaskId() {
            return this.taskId;
        }

    }

    public static class AppInstanceProfileSiteBrand extends TeaModel {
        /**
         * <p>The object key of the logo saved for the current site. This field is optional.</p>
         * 
         * <strong>example:</strong>
         * <p>native-brand/prod/WS20261206090000000001/0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef.png</p>
         */
        @NameInMap("LogoRef")
        public String logoRef;

        /**
         * <p>The short-lived logo preview URL for console display. Use LogoRef for persistent configuration. This field is optional.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://assets.example.com/native-brand/prod/WS20261206090000000001/0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef.png?Expires=1796546700&Signature=example-signature">https://assets.example.com/native-brand/prod/WS20261206090000000001/0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef.png?Expires=1796546700&amp;Signature=example-signature</a></p>
         */
        @NameInMap("LogoUrl")
        public String logoUrl;

        /**
         * <p>The brand name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample brand</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The revision number of the brand configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static AppInstanceProfileSiteBrand build(java.util.Map<String, ?> map) throws Exception {
            AppInstanceProfileSiteBrand self = new AppInstanceProfileSiteBrand();
            return TeaModel.build(map, self);
        }

        public AppInstanceProfileSiteBrand setLogoRef(String logoRef) {
            this.logoRef = logoRef;
            return this;
        }
        public String getLogoRef() {
            return this.logoRef;
        }

        public AppInstanceProfileSiteBrand setLogoUrl(String logoUrl) {
            this.logoUrl = logoUrl;
            return this;
        }
        public String getLogoUrl() {
            return this.logoUrl;
        }

        public AppInstanceProfileSiteBrand setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public AppInstanceProfileSiteBrand setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}
