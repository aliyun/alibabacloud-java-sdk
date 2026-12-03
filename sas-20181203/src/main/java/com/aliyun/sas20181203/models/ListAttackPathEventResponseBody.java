// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAttackPathEventResponseBody extends TeaModel {
    /**
     * <p>The list of attack path events.</p>
     */
    @NameInMap("AttackPathEventList")
    public java.util.List<ListAttackPathEventResponseBodyAttackPathEventList> attackPathEventList;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListAttackPathEventResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3956048F-9D73-5EDB-834B-4827BB48****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListAttackPathEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAttackPathEventResponseBody self = new ListAttackPathEventResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAttackPathEventResponseBody setAttackPathEventList(java.util.List<ListAttackPathEventResponseBodyAttackPathEventList> attackPathEventList) {
        this.attackPathEventList = attackPathEventList;
        return this;
    }
    public java.util.List<ListAttackPathEventResponseBodyAttackPathEventList> getAttackPathEventList() {
        return this.attackPathEventList;
    }

    public ListAttackPathEventResponseBody setPageInfo(ListAttackPathEventResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListAttackPathEventResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListAttackPathEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListAttackPathEventResponseBodyAttackPathEventListDstAsset extends TeaModel {
        /**
         * <p>The subtype of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-uf6a1tt9umxwoxqn****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The region ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>Indicates whether the asset is sensitive. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The asset is not sensitive.</li>
         * <li><strong>1</strong>: The asset is sensitive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("SensitiveAssetFlag")
        public Integer sensitiveAssetFlag;

        /**
         * <p>The vendor of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListAttackPathEventResponseBodyAttackPathEventListDstAsset build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathEventResponseBodyAttackPathEventListDstAsset self = new ListAttackPathEventResponseBodyAttackPathEventListDstAsset();
            return TeaModel.build(map, self);
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setSensitiveAssetFlag(Integer sensitiveAssetFlag) {
            this.sensitiveAssetFlag = sensitiveAssetFlag;
            return this;
        }
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class ListAttackPathEventResponseBodyAttackPathEventListSrcAsset extends TeaModel {
        /**
         * <p>The subtype of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The type of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18ifsr1tu1dx39****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The instance name.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The region ID of the cloud service asset instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>Indicates whether the asset is sensitive. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The asset is not sensitive.</li>
         * <li><strong>1</strong>: The asset is sensitive.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SensitiveAssetFlag")
        public Integer sensitiveAssetFlag;

        /**
         * <p>The vendor of the cloud service asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListAttackPathEventResponseBodyAttackPathEventListSrcAsset build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathEventResponseBodyAttackPathEventListSrcAsset self = new ListAttackPathEventResponseBodyAttackPathEventListSrcAsset();
            return TeaModel.build(map, self);
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setSensitiveAssetFlag(Integer sensitiveAssetFlag) {
            this.sensitiveAssetFlag = sensitiveAssetFlag;
            return this;
        }
        public Integer getSensitiveAssetFlag() {
            return this.sensitiveAssetFlag;
        }

        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class ListAttackPathEventResponseBodyAttackPathEventList extends TeaModel {
        /**
         * <p>The end asset.</p>
         */
        @NameInMap("DstAsset")
        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset dstAsset;

        /**
         * <p>The ID of the alert event.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("EventId")
        public Long eventId;

        /**
         * <p>The timestamp when the event was last detected. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1742869699000</p>
         */
        @NameInMap("LastTime")
        public Long lastTime;

        /**
         * <p>The path name.</p>
         * 
         * <strong>example:</strong>
         * <p>ecs_get_credential_by_create_login_profile</p>
         */
        @NameInMap("PathName")
        public String pathName;

        /**
         * <p>The description of the path name.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS Instance Can Obtain Long-term Access Credential by Enabling Console Logon for RAM User</p>
         */
        @NameInMap("PathNameDesc")
        public String pathNameDesc;

        /**
         * <p>The path type.</p>
         * 
         * <strong>example:</strong>
         * <p>role_escalation</p>
         */
        @NameInMap("PathType")
        public String pathType;

        /**
         * <p>The description of the path type.</p>
         * 
         * <strong>example:</strong>
         * <p>Privilege Escalation by Role</p>
         */
        @NameInMap("PathTypeDesc")
        public String pathTypeDesc;

        /**
         * <p>The risk level.</p>
         * 
         * <strong>example:</strong>
         * <p>suspicious</p>
         */
        @NameInMap("RiskLevel")
        public String riskLevel;

        /**
         * <p>The start asset.</p>
         */
        @NameInMap("SrcAsset")
        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset srcAsset;

        public static ListAttackPathEventResponseBodyAttackPathEventList build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathEventResponseBodyAttackPathEventList self = new ListAttackPathEventResponseBodyAttackPathEventList();
            return TeaModel.build(map, self);
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setDstAsset(ListAttackPathEventResponseBodyAttackPathEventListDstAsset dstAsset) {
            this.dstAsset = dstAsset;
            return this;
        }
        public ListAttackPathEventResponseBodyAttackPathEventListDstAsset getDstAsset() {
            return this.dstAsset;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setEventId(Long eventId) {
            this.eventId = eventId;
            return this;
        }
        public Long getEventId() {
            return this.eventId;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setLastTime(Long lastTime) {
            this.lastTime = lastTime;
            return this;
        }
        public Long getLastTime() {
            return this.lastTime;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setPathName(String pathName) {
            this.pathName = pathName;
            return this;
        }
        public String getPathName() {
            return this.pathName;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setPathNameDesc(String pathNameDesc) {
            this.pathNameDesc = pathNameDesc;
            return this;
        }
        public String getPathNameDesc() {
            return this.pathNameDesc;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setPathType(String pathType) {
            this.pathType = pathType;
            return this;
        }
        public String getPathType() {
            return this.pathType;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setPathTypeDesc(String pathTypeDesc) {
            this.pathTypeDesc = pathTypeDesc;
            return this;
        }
        public String getPathTypeDesc() {
            return this.pathTypeDesc;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public ListAttackPathEventResponseBodyAttackPathEventList setSrcAsset(ListAttackPathEventResponseBodyAttackPathEventListSrcAsset srcAsset) {
            this.srcAsset = srcAsset;
            return this;
        }
        public ListAttackPathEventResponseBodyAttackPathEventListSrcAsset getSrcAsset() {
            return this.srcAsset;
        }

    }

    public static class ListAttackPathEventResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries returned on the current page for a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number for a paging query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CurrentPage")
        public Integer currentPage;

        /**
         * <p>The number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Integer pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListAttackPathEventResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListAttackPathEventResponseBodyPageInfo self = new ListAttackPathEventResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListAttackPathEventResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListAttackPathEventResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListAttackPathEventResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListAttackPathEventResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
