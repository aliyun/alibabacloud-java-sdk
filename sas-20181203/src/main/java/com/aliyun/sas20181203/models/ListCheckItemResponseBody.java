// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListCheckItemResponseBody extends TeaModel {
    /**
     * <p>The list of check items.</p>
     */
    @NameInMap("CheckItems")
    public java.util.List<ListCheckItemResponseBodyCheckItems> checkItems;

    /**
     * <p>The page information for a paged query.</p>
     */
    @NameInMap("PageInfo")
    public ListCheckItemResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>9F4E6157-9600-5588-86B9-38F09067****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListCheckItemResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCheckItemResponseBody self = new ListCheckItemResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCheckItemResponseBody setCheckItems(java.util.List<ListCheckItemResponseBodyCheckItems> checkItems) {
        this.checkItems = checkItems;
        return this;
    }
    public java.util.List<ListCheckItemResponseBodyCheckItems> getCheckItems() {
        return this.checkItems;
    }

    public ListCheckItemResponseBody setPageInfo(ListCheckItemResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListCheckItemResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListCheckItemResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListCheckItemResponseBodyCheckItemsCustomConfigs extends TeaModel {
        /**
         * <p>The default value of the custom configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("DefaultValue")
        public String defaultValue;

        /**
         * <p>The name of the custom check configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>IPList</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The display name of the custom check configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>IP list</p>
         */
        @NameInMap("ShowName")
        public String showName;

        /**
         * <p>The JSON string that defines the type of the custom configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;LIST&quot;,&quot;range&quot;:[1,512],&quot;listType&quot;:{&quot;type&quot;:&quot;STRING&quot;,&quot;range&quot;:[0,22]}}</p>
         */
        @NameInMap("TypeDefine")
        public String typeDefine;

        /**
         * <p>The user-configured value of the custom configuration item.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListCheckItemResponseBodyCheckItemsCustomConfigs build(java.util.Map<String, ?> map) throws Exception {
            ListCheckItemResponseBodyCheckItemsCustomConfigs self = new ListCheckItemResponseBodyCheckItemsCustomConfigs();
            return TeaModel.build(map, self);
        }

        public ListCheckItemResponseBodyCheckItemsCustomConfigs setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public ListCheckItemResponseBodyCheckItemsCustomConfigs setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCheckItemResponseBodyCheckItemsCustomConfigs setShowName(String showName) {
            this.showName = showName;
            return this;
        }
        public String getShowName() {
            return this.showName;
        }

        public ListCheckItemResponseBodyCheckItemsCustomConfigs setTypeDefine(String typeDefine) {
            this.typeDefine = typeDefine;
            return this;
        }
        public String getTypeDefine() {
            return this.typeDefine;
        }

        public ListCheckItemResponseBodyCheckItemsCustomConfigs setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListCheckItemResponseBodyCheckItemsDescription extends TeaModel {
        /**
         * <p>The type of the check item description. Valid values:</p>
         * <ul>
         * <li><strong>text</strong>: Text</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The text content of the check item risk description when the description type is text.</p>
         * 
         * <strong>example:</strong>
         * <p>Checks whether strict access control policies are configured. Requirements: 1. If no blacklists and whitelist are configured, configure a whitelist first. 2. If a blacklist is configured, find the blacklist in the list of access control policies. We recommend that you do not configure an empty blacklist. 3. If a whitelist is configured, find the whitelist in the list of access control policies. We recommend that you do not configure an empty whitelist. Make sure that the whitelist does not contain 0.0.0.0. You can add the following IP addresses to the whitelist: ${IPList}.</p>
         */
        @NameInMap("Value")
        public String value;

        public static ListCheckItemResponseBodyCheckItemsDescription build(java.util.Map<String, ?> map) throws Exception {
            ListCheckItemResponseBodyCheckItemsDescription self = new ListCheckItemResponseBodyCheckItemsDescription();
            return TeaModel.build(map, self);
        }

        public ListCheckItemResponseBodyCheckItemsDescription setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public ListCheckItemResponseBodyCheckItemsDescription setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class ListCheckItemResponseBodyCheckItems extends TeaModel {
        /**
         * <p>The ID of the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>21</p>
         */
        @NameInMap("CheckId")
        public Long checkId;

        /**
         * <p>The name of the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>IPv4 Access Control</p>
         */
        @NameInMap("CheckShowName")
        public String checkShowName;

        /**
         * <p>The source type of the Threat Detection Service check item. Valid values:</p>
         * <ul>
         * <li><strong>CUSTOM</strong>: Custom</li>
         * <li><strong>SYSTEM</strong>: Predefined by the Threat Detection Service platform</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SYSTEM</p>
         */
        @NameInMap("CheckType")
        public String checkType;

        /**
         * <p>The list of custom check configurations.</p>
         */
        @NameInMap("CustomConfigs")
        public java.util.List<ListCheckItemResponseBodyCheckItemsCustomConfigs> customConfigs;

        /**
         * <p>The description of the check item.</p>
         */
        @NameInMap("Description")
        public ListCheckItemResponseBodyCheckItemsDescription description;

        /**
         * <p>The estimated number of authorizations to be consumed by the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("EstimatedCount")
        public Integer estimatedCount;

        /**
         * <p>The estimated number of instances affected by the check item.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InstanceEstimatedCount")
        public Integer instanceEstimatedCount;

        /**
         * <p>The asset subtype of the cloud service. Valid values:</p>
         * <ul>
         * <li>If <strong>InstanceType</strong> is set to <strong>ECS</strong>, valid values are:<ul>
         * <li><strong>INSTANCE</strong></li>
         * <li><strong>DISK</strong></li>
         * <li><strong>SECURITY_GROUP</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>ACR</strong>, valid values are:<ul>
         * <li><strong>REPOSITORY_ENTERPRISE</strong></li>
         * <li><strong>REPOSITORY_PERSON</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>RAM</strong>, valid values are:<ul>
         * <li><strong>ALIAS</strong></li>
         * <li><strong>USER</strong></li>
         * <li><strong>POLICY</strong></li>
         * <li><strong>GROUP</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to <strong>WAF</strong>, valid values are:<ul>
         * <li><strong>DOMAIN</strong></li>
         * </ul>
         * </li>
         * <li>If <strong>InstanceType</strong> is set to other values, valid values are:<ul>
         * <li><strong>INSTANCE</strong></li>
         * </ul>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>INSTANCE</p>
         */
        @NameInMap("InstanceSubType")
        public String instanceSubType;

        /**
         * <p>The asset type of the cloud service. Valid values:</p>
         * <ul>
         * <li><strong>ECS</strong>: cloud server</li>
         * <li><strong>SLB</strong>: Server Load Balancer (SLB)</li>
         * <li><strong>RDS</strong>: ApsaraDB RDS database</li>
         * <li><strong>MONGODB</strong>: ApsaraDB for MongoDB database</li>
         * <li><strong>KVSTORE</strong>: ApsaraDB for Redis database</li>
         * <li><strong>ACR</strong>: Container Registry</li>
         * <li><strong>CSK</strong>: CSK</li>
         * <li><strong>VPC</strong>: Virtual Private Cloud (VPC)</li>
         * <li><strong>ACTIONTRAIL</strong>: ActionTrail</li>
         * <li><strong>CDN</strong>: Content Delivery Network (CDN)</li>
         * <li><strong>CAS</strong>: Certificate Management Service</li>
         * <li><strong>RDC</strong>: Apsara DevOps</li>
         * <li><strong>RAM</strong>: Resource Access Management (RAM)</li>
         * <li><strong>DDOS</strong>: Distributed Denial of Service (DDoS)</li>
         * <li><strong>WAF</strong>: Web Application Firewall (WAF)</li>
         * <li><strong>OSS</strong>: Object Storage Service (OSS)</li>
         * <li><strong>POLARDB</strong>: PolarDB</li>
         * <li><strong>POSTGRESQL</strong>: PostgreSQL</li>
         * <li><strong>MSE</strong>: Microservices Engine (MSE)</li>
         * <li><strong>NAS</strong>: File Storage NAS</li>
         * <li><strong>SDDP</strong>: Sensitive Data Discovery and Protection (SDDP)</li>
         * <li><strong>EIP</strong>: Elastic IP Address (EIP)</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>API_GATEWAY</p>
         */
        @NameInMap("InstanceType")
        public String instanceType;

        /**
         * <p>The risk level of the check item. Valid values:</p>
         * <ul>
         * <li><strong>HIGH</strong>: High</li>
         * <li><strong>MEDIUM</strong>: Medium</li>
         * <li><strong>LOW</strong>: Low</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        /**
         * <p>The list of sections associated with the check item.</p>
         */
        @NameInMap("SectionIds")
        public java.util.List<Long> sectionIds;

        /**
         * <p>The vendor of the cloud asset. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Alibaba Cloud asset</li>
         * <li><strong>1</strong>: Non-cloud asset</li>
         * <li><strong>2</strong>: IDC asset</li>
         * <li><strong>3</strong>, <strong>4</strong>, <strong>5</strong>, and <strong>7</strong>: Assets of other cloud providers</li>
         * <li><strong>8</strong>: Simple Application Server</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public String vendor;

        public static ListCheckItemResponseBodyCheckItems build(java.util.Map<String, ?> map) throws Exception {
            ListCheckItemResponseBodyCheckItems self = new ListCheckItemResponseBodyCheckItems();
            return TeaModel.build(map, self);
        }

        public ListCheckItemResponseBodyCheckItems setCheckId(Long checkId) {
            this.checkId = checkId;
            return this;
        }
        public Long getCheckId() {
            return this.checkId;
        }

        public ListCheckItemResponseBodyCheckItems setCheckShowName(String checkShowName) {
            this.checkShowName = checkShowName;
            return this;
        }
        public String getCheckShowName() {
            return this.checkShowName;
        }

        public ListCheckItemResponseBodyCheckItems setCheckType(String checkType) {
            this.checkType = checkType;
            return this;
        }
        public String getCheckType() {
            return this.checkType;
        }

        public ListCheckItemResponseBodyCheckItems setCustomConfigs(java.util.List<ListCheckItemResponseBodyCheckItemsCustomConfigs> customConfigs) {
            this.customConfigs = customConfigs;
            return this;
        }
        public java.util.List<ListCheckItemResponseBodyCheckItemsCustomConfigs> getCustomConfigs() {
            return this.customConfigs;
        }

        public ListCheckItemResponseBodyCheckItems setDescription(ListCheckItemResponseBodyCheckItemsDescription description) {
            this.description = description;
            return this;
        }
        public ListCheckItemResponseBodyCheckItemsDescription getDescription() {
            return this.description;
        }

        public ListCheckItemResponseBodyCheckItems setEstimatedCount(Integer estimatedCount) {
            this.estimatedCount = estimatedCount;
            return this;
        }
        public Integer getEstimatedCount() {
            return this.estimatedCount;
        }

        public ListCheckItemResponseBodyCheckItems setInstanceEstimatedCount(Integer instanceEstimatedCount) {
            this.instanceEstimatedCount = instanceEstimatedCount;
            return this;
        }
        public Integer getInstanceEstimatedCount() {
            return this.instanceEstimatedCount;
        }

        public ListCheckItemResponseBodyCheckItems setInstanceSubType(String instanceSubType) {
            this.instanceSubType = instanceSubType;
            return this;
        }
        public String getInstanceSubType() {
            return this.instanceSubType;
        }

        public ListCheckItemResponseBodyCheckItems setInstanceType(String instanceType) {
            this.instanceType = instanceType;
            return this;
        }
        public String getInstanceType() {
            return this.instanceType;
        }

        public ListCheckItemResponseBodyCheckItems setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public ListCheckItemResponseBodyCheckItems setSectionIds(java.util.List<Long> sectionIds) {
            this.sectionIds = sectionIds;
            return this;
        }
        public java.util.List<Long> getSectionIds() {
            return this.sectionIds;
        }

        public ListCheckItemResponseBodyCheckItems setVendor(String vendor) {
            this.vendor = vendor;
            return this;
        }
        public String getVendor() {
            return this.vendor;
        }

    }

    public static class ListCheckItemResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries displayed on the current page in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number displayed in a paged query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>149</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListCheckItemResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListCheckItemResponseBodyPageInfo self = new ListCheckItemResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListCheckItemResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListCheckItemResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListCheckItemResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListCheckItemResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
