// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeDrSitePairsResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success. A value of a numeric string indicates the corresponding error code for a failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The return message. A value of successful indicates success. A failure returns an error description.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The current page number for a paging query. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page for a paging query. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID. The ID is generated and passed through by the POP gateway for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A20C92-85F8-8883-9741-74FFCEA51C9B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The list of site pairs.</p>
     */
    @NameInMap("SitePairs")
    public DescribeDrSitePairsResponseBodySitePairs sitePairs;

    /**
     * <p>Indicates whether the call is successful. If the value is false, the gateway maps the error to an API error based on the Code and Message parameters.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The total number of records that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>21</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static DescribeDrSitePairsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDrSitePairsResponseBody self = new DescribeDrSitePairsResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDrSitePairsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeDrSitePairsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeDrSitePairsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public DescribeDrSitePairsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public DescribeDrSitePairsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDrSitePairsResponseBody setSitePairs(DescribeDrSitePairsResponseBodySitePairs sitePairs) {
        this.sitePairs = sitePairs;
        return this;
    }
    public DescribeDrSitePairsResponseBodySitePairs getSitePairs() {
        return this.sitePairs;
    }

    public DescribeDrSitePairsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeDrSitePairsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo extends TeaModel {
        /**
         * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfProtectedServers")
        public Long diskSizeOfProtectedServers;

        /**
         * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfShadowServers")
        public Long diskSizeOfShadowServers;

        /**
         * <p>The number of protected instances under the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfProtectedServers")
        public Integer numberOfProtectedServers;

        /**
         * <p>The number of recovery points.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("NumberOfRecoveryPoints")
        public Integer numberOfRecoveryPoints;

        /**
         * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NumberOfShadowServers")
        public Integer numberOfShadowServers;

        /**
         * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfUnProtectedServers")
        public Integer numberOfUnProtectedServers;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1n7xtv3h1rnpxbvl</p>
         */
        @NameInMap("UserSecurityGroupId")
        public String userSecurityGroupId;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo self = new DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo();
            return TeaModel.build(map, self);
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setDiskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
            this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
            return this;
        }
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setDiskSizeOfShadowServers(Long diskSizeOfShadowServers) {
            this.diskSizeOfShadowServers = diskSizeOfShadowServers;
            return this;
        }
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setNumberOfProtectedServers(Integer numberOfProtectedServers) {
            this.numberOfProtectedServers = numberOfProtectedServers;
            return this;
        }
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setNumberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
            this.numberOfRecoveryPoints = numberOfRecoveryPoints;
            return this;
        }
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setNumberOfShadowServers(Integer numberOfShadowServers) {
            this.numberOfShadowServers = numberOfShadowServers;
            return this;
        }
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setNumberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
            this.numberOfUnProtectedServers = numberOfUnProtectedServers;
            return this;
        }
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setUserSecurityGroupId(String userSecurityGroupId) {
            this.userSecurityGroupId = userSecurityGroupId;
            return this;
        }
        public String getUserSecurityGroupId() {
            return this.userSecurityGroupId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo extends TeaModel {
        /**
         * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfProtectedServers")
        public Long diskSizeOfProtectedServers;

        /**
         * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfShadowServers")
        public Long diskSizeOfShadowServers;

        /**
         * <p>The number of protected instances under the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfProtectedServers")
        public Integer numberOfProtectedServers;

        /**
         * <p>The number of recovery points.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("NumberOfRecoveryPoints")
        public Integer numberOfRecoveryPoints;

        /**
         * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NumberOfShadowServers")
        public Integer numberOfShadowServers;

        /**
         * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfUnProtectedServers")
        public Integer numberOfUnProtectedServers;

        /**
         * <p>The security group ID.</p>
         * 
         * <strong>example:</strong>
         * <p>sg-bp1n7xtv3h1rnpxbvl</p>
         */
        @NameInMap("UserSecurityGroupId")
        public String userSecurityGroupId;

        /**
         * <p>The zone ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-h</p>
         */
        @NameInMap("ZoneId")
        public String zoneId;

        public static DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo build(java.util.Map<String, ?> map) throws Exception {
            DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo self = new DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo();
            return TeaModel.build(map, self);
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setDiskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
            this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
            return this;
        }
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setDiskSizeOfShadowServers(Long diskSizeOfShadowServers) {
            this.diskSizeOfShadowServers = diskSizeOfShadowServers;
            return this;
        }
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setNumberOfProtectedServers(Integer numberOfProtectedServers) {
            this.numberOfProtectedServers = numberOfProtectedServers;
            return this;
        }
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setNumberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
            this.numberOfRecoveryPoints = numberOfRecoveryPoints;
            return this;
        }
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setNumberOfShadowServers(Integer numberOfShadowServers) {
            this.numberOfShadowServers = numberOfShadowServers;
            return this;
        }
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setNumberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
            this.numberOfUnProtectedServers = numberOfUnProtectedServers;
            return this;
        }
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setUserSecurityGroupId(String userSecurityGroupId) {
            this.userSecurityGroupId = userSecurityGroupId;
            return this;
        }
        public String getUserSecurityGroupId() {
            return this.userSecurityGroupId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo setZoneId(String zoneId) {
            this.zoneId = zoneId;
            return this;
        }
        public String getZoneId() {
            return this.zoneId;
        }

    }

    public static class DescribeDrSitePairsResponseBodySitePairsSitePairStatistics extends TeaModel {
        /**
         * <p>The number of disks of protected instances under the site pair. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DiskCountOfProtectedServers")
        public Integer diskCountOfProtectedServers;

        /**
         * <p>The number of disks of unprotected instances under the site pair. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DiskCountOfUnprotectedServers")
        public Integer diskCountOfUnprotectedServers;

        /**
         * <p>The total disk capacity of protected instances in bytes. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfProtectedServers")
        public Long diskSizeOfProtectedServers;

        /**
         * <p>The total disk capacity of shadow ECS instances for protected instances in bytes. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfShadowServers")
        public Long diskSizeOfShadowServers;

        /**
         * <p>The total disk capacity of unprotected instances under the site pair in bytes. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>42949672960</p>
         */
        @NameInMap("DiskSizeOfUnprotectedServers")
        public Long diskSizeOfUnprotectedServers;

        /**
         * <p>The number of protected instances under the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfProtectedServers")
        public Integer numberOfProtectedServers;

        /**
         * <p>The number of protection groups under the site pair. A single site pair supports up to 512 protection groups. The current site pair list query operation does not return this statistical field.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfProtectionGroups")
        public Integer numberOfProtectionGroups;

        /**
         * <p>The number of recovery points.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("NumberOfRecoveryPoints")
        public Integer numberOfRecoveryPoints;

        /**
         * <p>The number of shadow ECS instances for protected instances. This field is returned only in continuous replication disaster recovery scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("NumberOfShadowServers")
        public Integer numberOfShadowServers;

        /**
         * <p>The number of unprotected instances under the site pair. Only ECS instances added to the site pair are counted.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NumberOfUnProtectedServers")
        public Integer numberOfUnProtectedServers;

        public static DescribeDrSitePairsResponseBodySitePairsSitePairStatistics build(java.util.Map<String, ?> map) throws Exception {
            DescribeDrSitePairsResponseBodySitePairsSitePairStatistics self = new DescribeDrSitePairsResponseBodySitePairsSitePairStatistics();
            return TeaModel.build(map, self);
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setDiskCountOfProtectedServers(Integer diskCountOfProtectedServers) {
            this.diskCountOfProtectedServers = diskCountOfProtectedServers;
            return this;
        }
        public Integer getDiskCountOfProtectedServers() {
            return this.diskCountOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setDiskCountOfUnprotectedServers(Integer diskCountOfUnprotectedServers) {
            this.diskCountOfUnprotectedServers = diskCountOfUnprotectedServers;
            return this;
        }
        public Integer getDiskCountOfUnprotectedServers() {
            return this.diskCountOfUnprotectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setDiskSizeOfProtectedServers(Long diskSizeOfProtectedServers) {
            this.diskSizeOfProtectedServers = diskSizeOfProtectedServers;
            return this;
        }
        public Long getDiskSizeOfProtectedServers() {
            return this.diskSizeOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setDiskSizeOfShadowServers(Long diskSizeOfShadowServers) {
            this.diskSizeOfShadowServers = diskSizeOfShadowServers;
            return this;
        }
        public Long getDiskSizeOfShadowServers() {
            return this.diskSizeOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setDiskSizeOfUnprotectedServers(Long diskSizeOfUnprotectedServers) {
            this.diskSizeOfUnprotectedServers = diskSizeOfUnprotectedServers;
            return this;
        }
        public Long getDiskSizeOfUnprotectedServers() {
            return this.diskSizeOfUnprotectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setNumberOfProtectedServers(Integer numberOfProtectedServers) {
            this.numberOfProtectedServers = numberOfProtectedServers;
            return this;
        }
        public Integer getNumberOfProtectedServers() {
            return this.numberOfProtectedServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setNumberOfProtectionGroups(Integer numberOfProtectionGroups) {
            this.numberOfProtectionGroups = numberOfProtectionGroups;
            return this;
        }
        public Integer getNumberOfProtectionGroups() {
            return this.numberOfProtectionGroups;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setNumberOfRecoveryPoints(Integer numberOfRecoveryPoints) {
            this.numberOfRecoveryPoints = numberOfRecoveryPoints;
            return this;
        }
        public Integer getNumberOfRecoveryPoints() {
            return this.numberOfRecoveryPoints;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setNumberOfShadowServers(Integer numberOfShadowServers) {
            this.numberOfShadowServers = numberOfShadowServers;
            return this;
        }
        public Integer getNumberOfShadowServers() {
            return this.numberOfShadowServers;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics setNumberOfUnProtectedServers(Integer numberOfUnProtectedServers) {
            this.numberOfUnProtectedServers = numberOfUnProtectedServers;
            return this;
        }
        public Integer getNumberOfUnProtectedServers() {
            return this.numberOfUnProtectedServers;
        }

    }

    public static class DescribeDrSitePairsResponseBodySitePairsSitePair extends TeaModel {
        /**
         * <p>The list of operations that can be performed on the site pair. CreateProtectionGroup is returned only when the site pair has zone mapping, vSwitch mapping, and security group mapping. Otherwise, an empty array is returned.</p>
         */
        @NameInMap("AllowActions")
        public java.util.List<String> allowActions;

        /**
         * <p>The creation time in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-15T03:37:11Z</p>
         */
        @NameInMap("CreateTime")
        public String createTime;

        /**
         * <p>The creation timestamp in seconds. The value is a 10-digit UNIX timestamp in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>1739155241</p>
         */
        @NameInMap("CreatedTime")
        public Long createdTime;

        /**
         * <p>The organization ID.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("OrganizationId")
        public String organizationId;

        /**
         * <p>The ID of the production cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>uniq</p>
         */
        @NameInMap("PrimaryCloudId")
        public String primaryCloudId;

        /**
         * <p>The region of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("PrimaryRegionId")
        public String primaryRegionId;

        /**
         * <p>The brief statistics of the production site. The current site pair list query operation returns a null object.</p>
         */
        @NameInMap("PrimarySiteInfo")
        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo primarySiteInfo;

        /**
         * <p>The name of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>Product</p>
         */
        @NameInMap("PrimarySiteName")
        public String primarySiteName;

        /**
         * <p>The type of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        @NameInMap("PrimarySiteType")
        public String primarySiteType;

        /**
         * <p>The VPC ID of the production site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1yi846esc2y08m6ws</p>
         */
        @NameInMap("PrimaryVpcId")
        public String primaryVpcId;

        /**
         * <p>The replication technology type. Valid values:</p>
         * <ul>
         * <li>hdr_ebs: Asynchronous cloud disk replication disaster recovery.</li>
         * <li>hdr_cdp: Continuous replication disaster recovery.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>hdr_ebs</p>
         */
        @NameInMap("ReplicationType")
        public String replicationType;

        /**
         * <p>The ID of the resource group to which the site pair belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>11</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The ID of the disaster recovery cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>uniq</p>
         */
        @NameInMap("SecondaryCloudId")
        public String secondaryCloudId;

        /**
         * <p>The region of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-shanghai</p>
         */
        @NameInMap("SecondaryRegionId")
        public String secondaryRegionId;

        /**
         * <p>The brief statistics of the disaster recovery site. The current site pair list query operation returns a null object.</p>
         */
        @NameInMap("SecondarySiteInfo")
        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo secondarySiteInfo;

        /**
         * <p>The name of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>DR</p>
         */
        @NameInMap("SecondarySiteName")
        public String secondarySiteName;

        /**
         * <p>The type of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>cloud</p>
         */
        @NameInMap("SecondarySiteType")
        public String secondarySiteType;

        /**
         * <p>The VPC ID of the disaster recovery site.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-j6c9tjfhp3nd9bjxh73</p>
         */
        @NameInMap("SecondaryVpcId")
        public String secondaryVpcId;

        /**
         * <p><strong>[Deprecated]</strong> The number of protected instances under the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ServerCount")
        public Integer serverCount;

        /**
         * <p>The ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0007l1j3pd3vpljjlpv3</p>
         */
        @NameInMap("SitePairId")
        public String sitePairId;

        /**
         * <p>The disaster recovery type. Valid values:</p>
         * <ul>
         * <li>zone2zone: Cross-zone disaster recovery.</li>
         * <li>cloud2cloud: Cross-region disaster recovery.</li>
         * <li>cross2cloud: Cross-cloud disaster recovery.</li>
         * <li>onpremise2cloud: On-premises to Alibaba Cloud.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zone2zone</p>
         */
        @NameInMap("SitePairType")
        public String sitePairType;

        /**
         * <p>The brief statistics of the site pair.</p>
         */
        @NameInMap("Statistics")
        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics statistics;

        /**
         * <p>The upgrade status of the site pair. Valid values:</p>
         * <ul>
         * <li>NonUpgradeable: Not upgradeable.</li>
         * <li>Upgradeable: Upgradeable.</li>
         * <li>UpgradeError: Upgrade error.</li>
         * <li>WaitForRestart: Waiting for restart.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NonUpgradeable</p>
         */
        @NameInMap("UpgradeStatus")
        public String upgradeStatus;

        /**
         * <p>The version of the site pair. The version increments when the site pair is modified.</p>
         * 
         * <strong>example:</strong>
         * <p>34</p>
         */
        @NameInMap("Version")
        public String version;

        public static DescribeDrSitePairsResponseBodySitePairsSitePair build(java.util.Map<String, ?> map) throws Exception {
            DescribeDrSitePairsResponseBodySitePairsSitePair self = new DescribeDrSitePairsResponseBodySitePairsSitePair();
            return TeaModel.build(map, self);
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setAllowActions(java.util.List<String> allowActions) {
            this.allowActions = allowActions;
            return this;
        }
        public java.util.List<String> getAllowActions() {
            return this.allowActions;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setCreatedTime(Long createdTime) {
            this.createdTime = createdTime;
            return this;
        }
        public Long getCreatedTime() {
            return this.createdTime;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setOrganizationId(String organizationId) {
            this.organizationId = organizationId;
            return this;
        }
        public String getOrganizationId() {
            return this.organizationId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimaryCloudId(String primaryCloudId) {
            this.primaryCloudId = primaryCloudId;
            return this;
        }
        public String getPrimaryCloudId() {
            return this.primaryCloudId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimaryRegionId(String primaryRegionId) {
            this.primaryRegionId = primaryRegionId;
            return this;
        }
        public String getPrimaryRegionId() {
            return this.primaryRegionId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimarySiteInfo(DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo primarySiteInfo) {
            this.primarySiteInfo = primarySiteInfo;
            return this;
        }
        public DescribeDrSitePairsResponseBodySitePairsSitePairPrimarySiteInfo getPrimarySiteInfo() {
            return this.primarySiteInfo;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimarySiteName(String primarySiteName) {
            this.primarySiteName = primarySiteName;
            return this;
        }
        public String getPrimarySiteName() {
            return this.primarySiteName;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimarySiteType(String primarySiteType) {
            this.primarySiteType = primarySiteType;
            return this;
        }
        public String getPrimarySiteType() {
            return this.primarySiteType;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setPrimaryVpcId(String primaryVpcId) {
            this.primaryVpcId = primaryVpcId;
            return this;
        }
        public String getPrimaryVpcId() {
            return this.primaryVpcId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setReplicationType(String replicationType) {
            this.replicationType = replicationType;
            return this;
        }
        public String getReplicationType() {
            return this.replicationType;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondaryCloudId(String secondaryCloudId) {
            this.secondaryCloudId = secondaryCloudId;
            return this;
        }
        public String getSecondaryCloudId() {
            return this.secondaryCloudId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondaryRegionId(String secondaryRegionId) {
            this.secondaryRegionId = secondaryRegionId;
            return this;
        }
        public String getSecondaryRegionId() {
            return this.secondaryRegionId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondarySiteInfo(DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo secondarySiteInfo) {
            this.secondarySiteInfo = secondarySiteInfo;
            return this;
        }
        public DescribeDrSitePairsResponseBodySitePairsSitePairSecondarySiteInfo getSecondarySiteInfo() {
            return this.secondarySiteInfo;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondarySiteName(String secondarySiteName) {
            this.secondarySiteName = secondarySiteName;
            return this;
        }
        public String getSecondarySiteName() {
            return this.secondarySiteName;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondarySiteType(String secondarySiteType) {
            this.secondarySiteType = secondarySiteType;
            return this;
        }
        public String getSecondarySiteType() {
            return this.secondarySiteType;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSecondaryVpcId(String secondaryVpcId) {
            this.secondaryVpcId = secondaryVpcId;
            return this;
        }
        public String getSecondaryVpcId() {
            return this.secondaryVpcId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setServerCount(Integer serverCount) {
            this.serverCount = serverCount;
            return this;
        }
        public Integer getServerCount() {
            return this.serverCount;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSitePairId(String sitePairId) {
            this.sitePairId = sitePairId;
            return this;
        }
        public String getSitePairId() {
            return this.sitePairId;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setSitePairType(String sitePairType) {
            this.sitePairType = sitePairType;
            return this;
        }
        public String getSitePairType() {
            return this.sitePairType;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setStatistics(DescribeDrSitePairsResponseBodySitePairsSitePairStatistics statistics) {
            this.statistics = statistics;
            return this;
        }
        public DescribeDrSitePairsResponseBodySitePairsSitePairStatistics getStatistics() {
            return this.statistics;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setUpgradeStatus(String upgradeStatus) {
            this.upgradeStatus = upgradeStatus;
            return this;
        }
        public String getUpgradeStatus() {
            return this.upgradeStatus;
        }

        public DescribeDrSitePairsResponseBodySitePairsSitePair setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class DescribeDrSitePairsResponseBodySitePairs extends TeaModel {
        /**
         * <p>The list of site pairs.</p>
         */
        @NameInMap("SitePair")
        public java.util.List<DescribeDrSitePairsResponseBodySitePairsSitePair> sitePair;

        public static DescribeDrSitePairsResponseBodySitePairs build(java.util.Map<String, ?> map) throws Exception {
            DescribeDrSitePairsResponseBodySitePairs self = new DescribeDrSitePairsResponseBodySitePairs();
            return TeaModel.build(map, self);
        }

        public DescribeDrSitePairsResponseBodySitePairs setSitePair(java.util.List<DescribeDrSitePairsResponseBodySitePairsSitePair> sitePair) {
            this.sitePair = sitePair;
            return this;
        }
        public java.util.List<DescribeDrSitePairsResponseBodySitePairsSitePair> getSitePair() {
            return this.sitePair;
        }

    }

}
