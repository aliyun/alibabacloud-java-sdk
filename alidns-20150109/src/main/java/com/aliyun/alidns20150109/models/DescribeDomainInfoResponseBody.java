// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alidns20150109.models;

import com.aliyun.tea.*;

public class DescribeDomainInfoResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the domain name is an Alibaba Cloud domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("AliDomain")
    public Boolean aliDomain;

    @NameInMap("AvailableTtls")
    public DescribeDomainInfoResponseBodyAvailableTtls availableTtls;

    /**
     * <p>The creation time. The time is displayed in UTC. Format: YYYY-MM-DDTHH:mmZ.</p>
     * 
     * <strong>example:</strong>
     * <p>2015-12-12T09:23Z</p>
     */
    @NameInMap("CreateTime")
    public String createTime;

    @NameInMap("DnsServers")
    public DescribeDomainInfoResponseBodyDnsServers dnsServers;

    /**
     * <p>The ID of the domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>00efd71a-7************</p>
     */
    @NameInMap("DomainId")
    public String domainId;

    /**
     * <p>The status of the log switch.</p>
     * 
     * <strong>example:</strong>
     * <p>CLOSE: Disabled status
     * OPEN: Enabling status</p>
     */
    @NameInMap("DomainLoggingSwitchStatus")
    public String domainLoggingSwitchStatus;

    /**
     * <p>The domain name.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("DomainName")
    public String domainName;

    /**
     * <p>The ID of the domain name group.</p>
     * 
     * <strong>example:</strong>
     * <p>2***</p>
     */
    @NameInMap("GroupId")
    public String groupId;

    /**
     * <p>The name of the domain name group.</p>
     * 
     * <strong>example:</strong>
     * <p>mygroup</p>
     */
    @NameInMap("GroupName")
    public String groupName;

    /**
     * <p>Indicates whether the domain name is under blackhole filtering.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InBlackHole")
    public Boolean inBlackHole;

    /**
     * <p>Indicates whether the domain name is under traffic scrubbing.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("InClean")
    public Boolean inClean;

    /**
     * <p>The time when the subscription instance expires. The time is displayed in UTC in the YYYY-MM-DDTHH:mmZ format.</p>
     * 
     * <strong>example:</strong>
     * <p>2015-12-12T09:23Z</p>
     */
    @NameInMap("InstanceEndTime")
    public String instanceEndTime;

    /**
     * <p>The ID of the Alibaba Cloud DNS instance.</p>
     * 
     * <strong>example:</strong>
     * <p>i-7**</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The type of the source line for DNS resolution requests.</p>
     * 
     * <strong>example:</strong>
     * <p>region_province</p>
     */
    @NameInMap("LineType")
    public String lineType;

    /**
     * <p>The minimum TTL.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("MinTtl")
    public Long minTtl;

    /**
     * <p>The Punycode of the domain name. This parameter is returned only for Chinese domain names.</p>
     * 
     * <strong>example:</strong>
     * <p>example.com</p>
     */
    @NameInMap("PunyCode")
    public String punyCode;

    /**
     * <p>The tree-structured list of source lines for DNS resolution requests.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;default&quot;:{},&quot;unicom&quot;:{},&quot;telecom&quot;:{},&quot;mobile&quot;:{},&quot;edu&quot;:{},&quot;oversea&quot;:{},&quot;baidu&quot;:{},&quot;biying&quot;:{},&quot;google&quot;:{}}</p>
     */
    @NameInMap("RecordLineTreeJson")
    public String recordLineTreeJson;

    @NameInMap("RecordLines")
    public DescribeDomainInfoResponseBodyRecordLines recordLines;

    /**
     * <p>Indicates whether the line is a regional line.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("RegionLines")
    public Boolean regionLines;

    /**
     * <p>The remark.</p>
     * 
     * <strong>example:</strong>
     * <p>remark</p>
     */
    @NameInMap("Remark")
    public String remark;

    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-aek3dj3******</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>Indicates whether secondary DNS is allowed.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("SlaveDns")
    public Boolean slaveDns;

    /**
     * <p>Indicates whether the queried domain name is a hosted subdomain. Valid values:</p>
     * <ul>
     * <li>true</li>
     * <li>false</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("SubDomain")
    public Boolean subDomain;

    /**
     * <p>The edition ID of Alibaba Cloud DNS. Valid values:</p>
     * <ul>
     * <li>version_enterprise_advanced: Enterprise Ultimate Edition.</li>
     * <li>version_personal: Personal Edition.</li>
     * <li>mianfei: Free Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>mianfei</p>
     */
    @NameInMap("VersionCode")
    public String versionCode;

    /**
     * <p>The edition name of Alibaba Cloud DNS.</p>
     * 
     * <strong>example:</strong>
     * <p>Enterprise Ultimate Edition</p>
     */
    @NameInMap("VersionName")
    public String versionName;

    public static DescribeDomainInfoResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeDomainInfoResponseBody self = new DescribeDomainInfoResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeDomainInfoResponseBody setAliDomain(Boolean aliDomain) {
        this.aliDomain = aliDomain;
        return this;
    }
    public Boolean getAliDomain() {
        return this.aliDomain;
    }

    public DescribeDomainInfoResponseBody setAvailableTtls(DescribeDomainInfoResponseBodyAvailableTtls availableTtls) {
        this.availableTtls = availableTtls;
        return this;
    }
    public DescribeDomainInfoResponseBodyAvailableTtls getAvailableTtls() {
        return this.availableTtls;
    }

    public DescribeDomainInfoResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public DescribeDomainInfoResponseBody setDnsServers(DescribeDomainInfoResponseBodyDnsServers dnsServers) {
        this.dnsServers = dnsServers;
        return this;
    }
    public DescribeDomainInfoResponseBodyDnsServers getDnsServers() {
        return this.dnsServers;
    }

    public DescribeDomainInfoResponseBody setDomainId(String domainId) {
        this.domainId = domainId;
        return this;
    }
    public String getDomainId() {
        return this.domainId;
    }

    public DescribeDomainInfoResponseBody setDomainLoggingSwitchStatus(String domainLoggingSwitchStatus) {
        this.domainLoggingSwitchStatus = domainLoggingSwitchStatus;
        return this;
    }
    public String getDomainLoggingSwitchStatus() {
        return this.domainLoggingSwitchStatus;
    }

    public DescribeDomainInfoResponseBody setDomainName(String domainName) {
        this.domainName = domainName;
        return this;
    }
    public String getDomainName() {
        return this.domainName;
    }

    public DescribeDomainInfoResponseBody setGroupId(String groupId) {
        this.groupId = groupId;
        return this;
    }
    public String getGroupId() {
        return this.groupId;
    }

    public DescribeDomainInfoResponseBody setGroupName(String groupName) {
        this.groupName = groupName;
        return this;
    }
    public String getGroupName() {
        return this.groupName;
    }

    public DescribeDomainInfoResponseBody setInBlackHole(Boolean inBlackHole) {
        this.inBlackHole = inBlackHole;
        return this;
    }
    public Boolean getInBlackHole() {
        return this.inBlackHole;
    }

    public DescribeDomainInfoResponseBody setInClean(Boolean inClean) {
        this.inClean = inClean;
        return this;
    }
    public Boolean getInClean() {
        return this.inClean;
    }

    public DescribeDomainInfoResponseBody setInstanceEndTime(String instanceEndTime) {
        this.instanceEndTime = instanceEndTime;
        return this;
    }
    public String getInstanceEndTime() {
        return this.instanceEndTime;
    }

    public DescribeDomainInfoResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public DescribeDomainInfoResponseBody setLineType(String lineType) {
        this.lineType = lineType;
        return this;
    }
    public String getLineType() {
        return this.lineType;
    }

    public DescribeDomainInfoResponseBody setMinTtl(Long minTtl) {
        this.minTtl = minTtl;
        return this;
    }
    public Long getMinTtl() {
        return this.minTtl;
    }

    public DescribeDomainInfoResponseBody setPunyCode(String punyCode) {
        this.punyCode = punyCode;
        return this;
    }
    public String getPunyCode() {
        return this.punyCode;
    }

    public DescribeDomainInfoResponseBody setRecordLineTreeJson(String recordLineTreeJson) {
        this.recordLineTreeJson = recordLineTreeJson;
        return this;
    }
    public String getRecordLineTreeJson() {
        return this.recordLineTreeJson;
    }

    public DescribeDomainInfoResponseBody setRecordLines(DescribeDomainInfoResponseBodyRecordLines recordLines) {
        this.recordLines = recordLines;
        return this;
    }
    public DescribeDomainInfoResponseBodyRecordLines getRecordLines() {
        return this.recordLines;
    }

    public DescribeDomainInfoResponseBody setRegionLines(Boolean regionLines) {
        this.regionLines = regionLines;
        return this;
    }
    public Boolean getRegionLines() {
        return this.regionLines;
    }

    public DescribeDomainInfoResponseBody setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public DescribeDomainInfoResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeDomainInfoResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public DescribeDomainInfoResponseBody setSlaveDns(Boolean slaveDns) {
        this.slaveDns = slaveDns;
        return this;
    }
    public Boolean getSlaveDns() {
        return this.slaveDns;
    }

    public DescribeDomainInfoResponseBody setSubDomain(Boolean subDomain) {
        this.subDomain = subDomain;
        return this;
    }
    public Boolean getSubDomain() {
        return this.subDomain;
    }

    public DescribeDomainInfoResponseBody setVersionCode(String versionCode) {
        this.versionCode = versionCode;
        return this;
    }
    public String getVersionCode() {
        return this.versionCode;
    }

    public DescribeDomainInfoResponseBody setVersionName(String versionName) {
        this.versionName = versionName;
        return this;
    }
    public String getVersionName() {
        return this.versionName;
    }

    public static class DescribeDomainInfoResponseBodyAvailableTtls extends TeaModel {
        @NameInMap("AvailableTtl")
        public java.util.List<String> availableTtl;

        public static DescribeDomainInfoResponseBodyAvailableTtls build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainInfoResponseBodyAvailableTtls self = new DescribeDomainInfoResponseBodyAvailableTtls();
            return TeaModel.build(map, self);
        }

        public DescribeDomainInfoResponseBodyAvailableTtls setAvailableTtl(java.util.List<String> availableTtl) {
            this.availableTtl = availableTtl;
            return this;
        }
        public java.util.List<String> getAvailableTtl() {
            return this.availableTtl;
        }

    }

    public static class DescribeDomainInfoResponseBodyDnsServers extends TeaModel {
        @NameInMap("DnsServer")
        public java.util.List<String> dnsServer;

        public static DescribeDomainInfoResponseBodyDnsServers build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainInfoResponseBodyDnsServers self = new DescribeDomainInfoResponseBodyDnsServers();
            return TeaModel.build(map, self);
        }

        public DescribeDomainInfoResponseBodyDnsServers setDnsServer(java.util.List<String> dnsServer) {
            this.dnsServer = dnsServer;
            return this;
        }
        public java.util.List<String> getDnsServer() {
            return this.dnsServer;
        }

    }

    public static class DescribeDomainInfoResponseBodyRecordLinesRecordLine extends TeaModel {
        @NameInMap("FatherCode")
        public String fatherCode;

        @NameInMap("LineCode")
        public String lineCode;

        @NameInMap("LineDisplayName")
        public String lineDisplayName;

        @NameInMap("LineName")
        public String lineName;

        public static DescribeDomainInfoResponseBodyRecordLinesRecordLine build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainInfoResponseBodyRecordLinesRecordLine self = new DescribeDomainInfoResponseBodyRecordLinesRecordLine();
            return TeaModel.build(map, self);
        }

        public DescribeDomainInfoResponseBodyRecordLinesRecordLine setFatherCode(String fatherCode) {
            this.fatherCode = fatherCode;
            return this;
        }
        public String getFatherCode() {
            return this.fatherCode;
        }

        public DescribeDomainInfoResponseBodyRecordLinesRecordLine setLineCode(String lineCode) {
            this.lineCode = lineCode;
            return this;
        }
        public String getLineCode() {
            return this.lineCode;
        }

        public DescribeDomainInfoResponseBodyRecordLinesRecordLine setLineDisplayName(String lineDisplayName) {
            this.lineDisplayName = lineDisplayName;
            return this;
        }
        public String getLineDisplayName() {
            return this.lineDisplayName;
        }

        public DescribeDomainInfoResponseBodyRecordLinesRecordLine setLineName(String lineName) {
            this.lineName = lineName;
            return this;
        }
        public String getLineName() {
            return this.lineName;
        }

    }

    public static class DescribeDomainInfoResponseBodyRecordLines extends TeaModel {
        @NameInMap("RecordLine")
        public java.util.List<DescribeDomainInfoResponseBodyRecordLinesRecordLine> recordLine;

        public static DescribeDomainInfoResponseBodyRecordLines build(java.util.Map<String, ?> map) throws Exception {
            DescribeDomainInfoResponseBodyRecordLines self = new DescribeDomainInfoResponseBodyRecordLines();
            return TeaModel.build(map, self);
        }

        public DescribeDomainInfoResponseBodyRecordLines setRecordLine(java.util.List<DescribeDomainInfoResponseBodyRecordLinesRecordLine> recordLine) {
            this.recordLine = recordLine;
            return this;
        }
        public java.util.List<DescribeDomainInfoResponseBodyRecordLinesRecordLine> getRecordLine() {
            return this.recordLine;
        }

    }

}
