// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckResultRequest extends TeaModel {
    /**
     * <p>The list of check item IDs.</p>
     */
    @NameInMap("CheckIds")
    public java.util.List<Long> checkIds;

    /**
     * <p>The keyword for fuzzy search of check items.</p>
     * 
     * <strong>example:</strong>
     * <p>OSS</p>
     */
    @NameInMap("CheckKey")
    public String checkKey;

    /**
     * <p>The source type of the Threat Detection Service check item.</p>
     */
    @NameInMap("CheckTypes")
    public java.util.List<String> checkTypes;

    /**
     * <p>The list of policy IDs.</p>
     */
    @NameInMap("ConfigIds")
    public java.util.List<String> configIds;

    /**
     * <p>The page number of the current page for a paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CurrentPage")
    public Integer currentPage;

    /**
     * <p>Specifies whether the check item supports custom parameters. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Supported.</li>
     * <li><strong>false</strong>: Not supported.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("CustomParam")
    public Boolean customParam;

    /**
     * <p>The instance IDs of the cloud services to query. Separate multiple instance IDs with commas (,).</p>
     */
    @NameInMap("InstanceIds")
    public java.util.List<String> instanceIds;

    /**
     * <p>The asset types of the cloud services. Valid values:</p>
     * <ul>
     * <li><strong>ECS</strong>: Elastic Compute Service (ECS) server.</li>
     * <li><strong>SLB</strong>: load balancing.</li>
     * <li><strong>RDS</strong>: RDS database.</li>
     * <li><strong>MONGODB</strong>: MongoDB database.</li>
     * <li><strong>KVSTORE</strong>: Redis database.</li>
     * <li><strong>ACR</strong>: Container Registry.</li>
     * <li><strong>CSK</strong>: Container Service for Kubernetes.</li>
     * <li><strong>VPC</strong>: Virtual Private Cloud (VPC).</li>
     * <li><strong>ACTIONTRAIL</strong>: ActionTrail.</li>
     * <li><strong>CDN</strong>: Content Delivery Network (CDN).</li>
     * <li><strong>CAS</strong>: Certificate Management Service.</li>
     * <li><strong>RDC</strong>: Apsara Devops.</li>
     * <li><strong>RAM</strong>: Resource Access Management (RAM).</li>
     * <li><strong>DDOS</strong>: distributed deny of service.</li>
     * <li><strong>WAF</strong>: Web Application Firewall (WAF).</li>
     * <li><strong>OSS</strong>: Object Storage Service (OSS).</li>
     * <li><strong>POLARDB</strong>: PolarDB.</li>
     * <li><strong>POSTGRESQL</strong>: PostgreSQL.</li>
     * <li><strong>MSE</strong>: Microservices Engine (MSE).</li>
     * <li><strong>NAS</strong>: File Storage NAS.</li>
     * <li><strong>SDDP</strong>: Data Security Center.</li>
     * <li><strong>EIP</strong>: Elastic IP Address (EIP).</li>
     * </ul>
     */
    @NameInMap("InstanceTypes")
    public java.util.List<String> instanceTypes;

    /**
     * <p>The language of the request and response. Default value: <strong>zh</strong>. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The end time for the last check filter.</p>
     * 
     * <strong>example:</strong>
     * <p>1794153700000</p>
     */
    @NameInMap("LastCheckTimeEnd")
    public Long lastCheckTimeEnd;

    /**
     * <p>The start time for the last check filter.</p>
     * 
     * <strong>example:</strong>
     * <p>1794153600000</p>
     */
    @NameInMap("LastCheckTimeStart")
    public Long lastCheckTimeStart;

    /**
     * <p>Specifies whether repair is supported. Valid values:</p>
     * <ul>
     * <li><strong>SUPPORT_REPAIR</strong>: Supported.</li>
     * <li><strong>NOT_SUPPORT_REPAIR</strong>: Not supported.</li>
     * </ul>
     */
    @NameInMap("OperationTypes")
    public java.util.List<String> operationTypes;

    /**
     * <p>The maximum number of entries per page for a paging query. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The region ID of the instance. Valid values:</p>
     * <ul>
     * <li><strong>cn-hangzhou</strong>: China (Hangzhou).</li>
     * <li><strong>ap-southeast-1</strong>: Singapore.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The list of requirement IDs.</p>
     */
    @NameInMap("RequirementIds")
    public java.util.List<Long> requirementIds;

    /**
     * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The risk levels of the check items. Separate multiple risk levels with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>HIGH</strong>: High.</li>
     * <li><strong>MEDIUM</strong>: Medium.</li>
     * <li><strong>LOW</strong>: Low.</li>
     * </ul>
     */
    @NameInMap("RiskLevels")
    public java.util.List<String> riskLevels;

    /**
     * <p>The sort type for check items. Valid values:</p>
     * <ul>
     * <li><strong>RISK_LEVEL</strong>: Risk level.</li>
     * <li><strong>STATUS</strong>: Check item status.</li>
     * </ul>
     */
    @NameInMap("SortTypes")
    public java.util.List<String> sortTypes;

    /**
     * <p>The list of standard IDs.</p>
     */
    @NameInMap("StandardIds")
    public java.util.List<Long> standardIds;

    /**
     * <p>The list of check item statuses. Separate multiple statuses with commas (,). Valid values:</p>
     * <ul>
     * <li><strong>PASS</strong>: Passed.</li>
     * <li><strong>NOT_PASS</strong>: Not passed.</li>
     * <li><strong>CHECKING</strong>: Checking.</li>
     * <li><strong>NOT_CHECK</strong>: Not checked.</li>
     * <li><strong>WHITELIST</strong>: Whitelisted.</li>
     * <li><strong>FAILED</strong>: Failed.</li>
     * </ul>
     */
    @NameInMap("Statuses")
    public java.util.List<String> statuses;

    /**
     * <p>Deletes the custom category in custom check items.</p>
     */
    @NameInMap("TaskSources")
    public java.util.List<String> taskSources;

    /**
     * <p>The list of check standard types.</p>
     */
    @NameInMap("Types")
    public java.util.List<String> types;

    /**
     * <p>The cloud provider. Valid values:</p>
     * <ul>
     * <li><strong>ALIYUN</strong>: Alibaba Cloud.</li>
     * <li><strong>TENCENT</strong>: Other cloud providers.</li>
     * <li><strong>AWS</strong>: Other cloud providers.</li>
     * <li><strong>MICROSOFT</strong>: Other cloud providers.</li>
     * </ul>
     */
    @NameInMap("Vendors")
    public java.util.List<String> vendors;

    public static ListCheckResultRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCheckResultRequest self = new ListCheckResultRequest();
        return TeaModel.build(map, self);
    }

    public ListCheckResultRequest setCheckIds(java.util.List<Long> checkIds) {
        this.checkIds = checkIds;
        return this;
    }
    public java.util.List<Long> getCheckIds() {
        return this.checkIds;
    }

    public ListCheckResultRequest setCheckKey(String checkKey) {
        this.checkKey = checkKey;
        return this;
    }
    public String getCheckKey() {
        return this.checkKey;
    }

    public ListCheckResultRequest setCheckTypes(java.util.List<String> checkTypes) {
        this.checkTypes = checkTypes;
        return this;
    }
    public java.util.List<String> getCheckTypes() {
        return this.checkTypes;
    }

    public ListCheckResultRequest setConfigIds(java.util.List<String> configIds) {
        this.configIds = configIds;
        return this;
    }
    public java.util.List<String> getConfigIds() {
        return this.configIds;
    }

    public ListCheckResultRequest setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
        return this;
    }
    public Integer getCurrentPage() {
        return this.currentPage;
    }

    public ListCheckResultRequest setCustomParam(Boolean customParam) {
        this.customParam = customParam;
        return this;
    }
    public Boolean getCustomParam() {
        return this.customParam;
    }

    public ListCheckResultRequest setInstanceIds(java.util.List<String> instanceIds) {
        this.instanceIds = instanceIds;
        return this;
    }
    public java.util.List<String> getInstanceIds() {
        return this.instanceIds;
    }

    public ListCheckResultRequest setInstanceTypes(java.util.List<String> instanceTypes) {
        this.instanceTypes = instanceTypes;
        return this;
    }
    public java.util.List<String> getInstanceTypes() {
        return this.instanceTypes;
    }

    public ListCheckResultRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ListCheckResultRequest setLastCheckTimeEnd(Long lastCheckTimeEnd) {
        this.lastCheckTimeEnd = lastCheckTimeEnd;
        return this;
    }
    public Long getLastCheckTimeEnd() {
        return this.lastCheckTimeEnd;
    }

    public ListCheckResultRequest setLastCheckTimeStart(Long lastCheckTimeStart) {
        this.lastCheckTimeStart = lastCheckTimeStart;
        return this;
    }
    public Long getLastCheckTimeStart() {
        return this.lastCheckTimeStart;
    }

    public ListCheckResultRequest setOperationTypes(java.util.List<String> operationTypes) {
        this.operationTypes = operationTypes;
        return this;
    }
    public java.util.List<String> getOperationTypes() {
        return this.operationTypes;
    }

    public ListCheckResultRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCheckResultRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public ListCheckResultRequest setRequirementIds(java.util.List<Long> requirementIds) {
        this.requirementIds = requirementIds;
        return this;
    }
    public java.util.List<Long> getRequirementIds() {
        return this.requirementIds;
    }

    public ListCheckResultRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListCheckResultRequest setRiskLevels(java.util.List<String> riskLevels) {
        this.riskLevels = riskLevels;
        return this;
    }
    public java.util.List<String> getRiskLevels() {
        return this.riskLevels;
    }

    public ListCheckResultRequest setSortTypes(java.util.List<String> sortTypes) {
        this.sortTypes = sortTypes;
        return this;
    }
    public java.util.List<String> getSortTypes() {
        return this.sortTypes;
    }

    public ListCheckResultRequest setStandardIds(java.util.List<Long> standardIds) {
        this.standardIds = standardIds;
        return this;
    }
    public java.util.List<Long> getStandardIds() {
        return this.standardIds;
    }

    public ListCheckResultRequest setStatuses(java.util.List<String> statuses) {
        this.statuses = statuses;
        return this;
    }
    public java.util.List<String> getStatuses() {
        return this.statuses;
    }

    public ListCheckResultRequest setTaskSources(java.util.List<String> taskSources) {
        this.taskSources = taskSources;
        return this;
    }
    public java.util.List<String> getTaskSources() {
        return this.taskSources;
    }

    public ListCheckResultRequest setTypes(java.util.List<String> types) {
        this.types = types;
        return this;
    }
    public java.util.List<String> getTypes() {
        return this.types;
    }

    public ListCheckResultRequest setVendors(java.util.List<String> vendors) {
        this.vendors = vendors;
        return this;
    }
    public java.util.List<String> getVendors() {
        return this.vendors;
    }

}
