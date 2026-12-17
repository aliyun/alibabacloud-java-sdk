// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListDiscoveryAssetsResponseBody extends TeaModel {
    /**
     * <p>The asset discovery list.</p>
     */
    @NameInMap("DiscoveryAssets")
    public java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssets> discoveryAssets;

    /**
     * <p>The pagination information.</p>
     */
    @NameInMap("PageInfo")
    public ListDiscoveryAssetsResponseBodyPageInfo pageInfo;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3B3F3A90-46A5-4023-A2D8-D68B14262F96</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListDiscoveryAssetsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListDiscoveryAssetsResponseBody self = new ListDiscoveryAssetsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListDiscoveryAssetsResponseBody setDiscoveryAssets(java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssets> discoveryAssets) {
        this.discoveryAssets = discoveryAssets;
        return this;
    }
    public java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssets> getDiscoveryAssets() {
        return this.discoveryAssets;
    }

    public ListDiscoveryAssetsResponseBody setPageInfo(ListDiscoveryAssetsResponseBodyPageInfo pageInfo) {
        this.pageInfo = pageInfo;
        return this;
    }
    public ListDiscoveryAssetsResponseBodyPageInfo getPageInfo() {
        return this.pageInfo;
    }

    public ListDiscoveryAssetsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo extends TeaModel {
        /**
         * <p>The subtype of the cloud asset.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetSubType")
        public Integer assetSubType;

        /**
         * <p>The cloud asset type.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("AssetType")
        public Integer assetType;

        /**
         * <p>The instance ID of the cloud asset.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp18ifsr1tu1dx39****</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The name of the cloud asset instance. If the name is empty, the instance ID is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>db-server-01</p>
         */
        @NameInMap("InstanceName")
        public String instanceName;

        /**
         * <p>The region ID of the cloud asset.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The vendor of the cloud asset. A value of 0 indicates Alibaba Cloud.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Vendor")
        public Integer vendor;

        public static ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo self = new ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo();
            return TeaModel.build(map, self);
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setAssetSubType(Integer assetSubType) {
            this.assetSubType = assetSubType;
            return this;
        }
        public Integer getAssetSubType() {
            return this.assetSubType;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setAssetType(Integer assetType) {
            this.assetType = assetType;
            return this;
        }
        public Integer getAssetType() {
            return this.assetType;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo setVendor(Integer vendor) {
            this.vendor = vendor;
            return this;
        }
        public Integer getVendor() {
            return this.vendor;
        }

    }

    public static class ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList extends TeaModel {
        /**
         * <p>The tag ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TagId")
        public Long tagId;

        public static ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList build(java.util.Map<String, ?> map) throws Exception {
            ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList self = new ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList();
            return TeaModel.build(map, self);
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList setTagId(Long tagId) {
            this.tagId = tagId;
            return this;
        }
        public Long getTagId() {
            return this.tagId;
        }

    }

    public static class ListDiscoveryAssetsResponseBodyDiscoveryAssets extends TeaModel {
        /**
         * <p>The public key algorithm of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>RSA</p>
         */
        @NameInMap("Algorithm")
        public String algorithm;

        /**
         * <p>The list of application components.</p>
         */
        @NameInMap("ApplicationList")
        public java.util.List<String> applicationList;

        /**
         * <p>The number of cloud assets associated with the IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("AssetCount")
        public Integer assetCount;

        /**
         * <p>The asset details. The value is a JSON string and is returned only in the subdomain scenario. Keys include portPreview (port preview list), portTotalCount, urlCount, pageUrlCount, apiUrlCount, staticUrlCount, and apiCount.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;portPreview&quot;:[&quot;80&quot;,&quot;443&quot;],&quot;portTotalCount&quot;:2,&quot;urlCount&quot;:10,&quot;pageUrlCount&quot;:6,&quot;apiUrlCount&quot;:4,&quot;staticUrlCount&quot;:3,&quot;apiCount&quot;:2}</p>
         */
        @NameInMap("AssetDetail")
        public String assetDetail;

        /**
         * <p>The associated cloud asset information.</p>
         */
        @NameInMap("AssetInfo")
        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo assetInfo;

        /**
         * <p>The organization of the certificate subject.</p>
         * 
         * <strong>example:</strong>
         * <p>Example Organization</p>
         */
        @NameInMap("Brand")
        public String brand;

        /**
         * <p>The certificate type.</p>
         * 
         * <strong>example:</strong>
         * <p>DV</p>
         */
        @NameInMap("CertType")
        public String certType;

        /**
         * <p>The certificate version.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("CertVersion")
        public String certVersion;

        /**
         * <p>The country to which the IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>CN</p>
         */
        @NameInMap("Country")
        public String country;

        /**
         * <p>The creation time. The value is a UNIX timestamp in milliseconds. In the subdomain scenario, this is the WHOIS registration time. In the certificate scenario, this is the effective period of the certificate. In the website scenario, this is the discovery time.</p>
         * 
         * <strong>example:</strong>
         * <p>1657244824669</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The WHOIS name server information. The value is a raw string and may be a JSON array string.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ns1.example.test&quot;]</p>
         */
        @NameInMap("Dns")
        public String dns;

        /**
         * <p>The subdomain. In the domain name details scenario, this is a concatenation of the domain name and port. In the cloud resource scenario, this is the asset key.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.test">www.example.test</a></p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The original WHOIS domain name status.</p>
         * 
         * <strong>example:</strong>
         * <p>ok</p>
         */
        @NameInMap("DomainStatus")
        public String domainStatus;

        /**
         * <p>The expiration time. The value is a UNIX timestamp in milliseconds. In the subdomain scenario, this is the WHOIS expiration time. In the certificate scenario, this is the expiration time of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>1688780824669</p>
         */
        @NameInMap("ExpireTime")
        public Long expireTime;

        /**
         * <p>The ISP to which the IP address belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba</p>
         */
        @NameInMap("ISP")
        public String ISP;

        /**
         * <p>The ID of the asset record.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("Id")
        public Long id;

        /**
         * <p>The IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.3.4</p>
         */
        @NameInMap("IpAddress")
        public String ipAddress;

        /**
         * <p>The organization of the certificate issuer.</p>
         * 
         * <strong>example:</strong>
         * <p>Example CA</p>
         */
        @NameInMap("Issuer")
        public String issuer;

        /**
         * <p>The certificate status. Valid values:</p>
         * <ul>
         * <li><strong>ASSIGNED</strong>: Normal.</li>
         * <li><strong>EXPIRED</strong>: Expired.</li>
         * <li><strong>INVALID</strong>: Invalid.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASSIGNED</p>
         */
        @NameInMap("LicenseStatus")
        public String licenseStatus;

        /**
         * <p>The owning department. This field is returned only in the subdomain scenario.</p>
         * 
         * <strong>example:</strong>
         * <p>Security Department</p>
         */
        @NameInMap("OwnerDepartment")
        public String ownerDepartment;

        /**
         * <p>The port.</p>
         * 
         * <strong>example:</strong>
         * <p>8443</p>
         */
        @NameInMap("Port")
        public String port;

        /**
         * <p>The number of open ports for the IP address.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("PortCount")
        public Integer portCount;

        /**
         * <p>The product fingerprint.</p>
         * 
         * <strong>example:</strong>
         * <p>nginx</p>
         */
        @NameInMap("Product")
        public String product;

        /**
         * <p>The protocol.</p>
         * 
         * <strong>example:</strong>
         * <p>https</p>
         */
        @NameInMap("Protocol")
        public String protocol;

        /**
         * <p>The domain name registrar.</p>
         * 
         * <strong>example:</strong>
         * <p>DNSPod, Inc.</p>
         */
        @NameInMap("Reg")
        public String reg;

        /**
         * <p>The list of associated domain names.</p>
         */
        @NameInMap("RelatedDomain")
        public java.util.List<String> relatedDomain;

        /**
         * <p>The list of associated IP addresses.</p>
         */
        @NameInMap("RelatedIP")
        public java.util.List<String> relatedIP;

        /**
         * <p>The ID of the cloud resource associated with the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-8vb3a9f2****</p>
         */
        @NameInMap("ResourceId")
        public String resourceId;

        /**
         * <p>The name of the cloud resource associated with the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>example-cert-resource</p>
         */
        @NameInMap("ResourceName")
        public String resourceName;

        /**
         * <p>The root domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>example.test</p>
         */
        @NameInMap("RootDomain")
        public String rootDomain;

        /**
         * <p>The certificate serial number sequence.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D4E5F</p>
         */
        @NameInMap("SerialNumber")
        public String serialNumber;

        /**
         * <p>The service fingerprint.</p>
         * 
         * <strong>example:</strong>
         * <p>https</p>
         */
        @NameInMap("Service")
        public String service;

        /**
         * <p>The asset source. Valid values:</p>
         * <ul>
         * <li><strong>CLOUD_ASSET</strong>: Cloud asset.</li>
         * <li><strong>MULTI_CLOUD_ASSET</strong>: Multi-cloud asset.</li>
         * <li><strong>OUT_CLOUD</strong>: Asset outside the cloud.</li>
         * <li><strong>BLUE_TEAM_SCAN</strong>: Blue team scan.</li>
         * <li><strong>ALIYUN_OPENAPI</strong>: Alibaba Cloud OpenAPI.</li>
         * <li><strong>BLUE_TEAM_CUSTOM_FEATURE</strong>: Blue team custom feature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CLOUD_ASSET</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The ownership status of the asset. Valid values:</p>
         * <ul>
         * <li><strong>ASSIGNED</strong>: Confirmed.</li>
         * <li><strong>UNCONFIRMED</strong>: Unconfirmed.</li>
         * <li><strong>UNDER_INVESTIGATION</strong>: Under investigation.</li>
         * <li><strong>IGNORED</strong>: Ignored.</li>
         * <li><strong>NOT_OWNED</strong>: Not owned.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ASSIGNED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The subdomain to which the website belongs.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.test">www.example.test</a></p>
         */
        @NameInMap("SubDomain")
        public String subDomain;

        /**
         * <p>The list of asset tags. The list returns only TagId.</p>
         */
        @NameInMap("TagList")
        public java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList> tagList;

        /**
         * <p>The website name. This field is not returned in the current version.</p>
         * 
         * <strong>example:</strong>
         * <p>example-site</p>
         */
        @NameInMap("WebName")
        public String webName;

        /**
         * <p>The website URL.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.test/one">https://www.example.test/one</a></p>
         */
        @NameInMap("WebUrl")
        public String webUrl;

        /**
         * <p>The website version. This field is not returned in the current version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("WebVersion")
        public String webVersion;

        public static ListDiscoveryAssetsResponseBodyDiscoveryAssets build(java.util.Map<String, ?> map) throws Exception {
            ListDiscoveryAssetsResponseBodyDiscoveryAssets self = new ListDiscoveryAssetsResponseBodyDiscoveryAssets();
            return TeaModel.build(map, self);
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setApplicationList(java.util.List<String> applicationList) {
            this.applicationList = applicationList;
            return this;
        }
        public java.util.List<String> getApplicationList() {
            return this.applicationList;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setAssetCount(Integer assetCount) {
            this.assetCount = assetCount;
            return this;
        }
        public Integer getAssetCount() {
            return this.assetCount;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setAssetDetail(String assetDetail) {
            this.assetDetail = assetDetail;
            return this;
        }
        public String getAssetDetail() {
            return this.assetDetail;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setAssetInfo(ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo assetInfo) {
            this.assetInfo = assetInfo;
            return this;
        }
        public ListDiscoveryAssetsResponseBodyDiscoveryAssetsAssetInfo getAssetInfo() {
            return this.assetInfo;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setBrand(String brand) {
            this.brand = brand;
            return this;
        }
        public String getBrand() {
            return this.brand;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setCertType(String certType) {
            this.certType = certType;
            return this;
        }
        public String getCertType() {
            return this.certType;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setCertVersion(String certVersion) {
            this.certVersion = certVersion;
            return this;
        }
        public String getCertVersion() {
            return this.certVersion;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setCountry(String country) {
            this.country = country;
            return this;
        }
        public String getCountry() {
            return this.country;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setDns(String dns) {
            this.dns = dns;
            return this;
        }
        public String getDns() {
            return this.dns;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setDomainStatus(String domainStatus) {
            this.domainStatus = domainStatus;
            return this;
        }
        public String getDomainStatus() {
            return this.domainStatus;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setExpireTime(Long expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public Long getExpireTime() {
            return this.expireTime;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setISP(String ISP) {
            this.ISP = ISP;
            return this;
        }
        public String getISP() {
            return this.ISP;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
            return this;
        }
        public String getIpAddress() {
            return this.ipAddress;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setLicenseStatus(String licenseStatus) {
            this.licenseStatus = licenseStatus;
            return this;
        }
        public String getLicenseStatus() {
            return this.licenseStatus;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setOwnerDepartment(String ownerDepartment) {
            this.ownerDepartment = ownerDepartment;
            return this;
        }
        public String getOwnerDepartment() {
            return this.ownerDepartment;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setPort(String port) {
            this.port = port;
            return this;
        }
        public String getPort() {
            return this.port;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setPortCount(Integer portCount) {
            this.portCount = portCount;
            return this;
        }
        public Integer getPortCount() {
            return this.portCount;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setReg(String reg) {
            this.reg = reg;
            return this;
        }
        public String getReg() {
            return this.reg;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setRelatedDomain(java.util.List<String> relatedDomain) {
            this.relatedDomain = relatedDomain;
            return this;
        }
        public java.util.List<String> getRelatedDomain() {
            return this.relatedDomain;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setRelatedIP(java.util.List<String> relatedIP) {
            this.relatedIP = relatedIP;
            return this;
        }
        public java.util.List<String> getRelatedIP() {
            return this.relatedIP;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setRootDomain(String rootDomain) {
            this.rootDomain = rootDomain;
            return this;
        }
        public String getRootDomain() {
            return this.rootDomain;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setSerialNumber(String serialNumber) {
            this.serialNumber = serialNumber;
            return this;
        }
        public String getSerialNumber() {
            return this.serialNumber;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setService(String service) {
            this.service = service;
            return this;
        }
        public String getService() {
            return this.service;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setSubDomain(String subDomain) {
            this.subDomain = subDomain;
            return this;
        }
        public String getSubDomain() {
            return this.subDomain;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setTagList(java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList> tagList) {
            this.tagList = tagList;
            return this;
        }
        public java.util.List<ListDiscoveryAssetsResponseBodyDiscoveryAssetsTagList> getTagList() {
            return this.tagList;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setWebName(String webName) {
            this.webName = webName;
            return this;
        }
        public String getWebName() {
            return this.webName;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setWebUrl(String webUrl) {
            this.webUrl = webUrl;
            return this;
        }
        public String getWebUrl() {
            return this.webUrl;
        }

        public ListDiscoveryAssetsResponseBodyDiscoveryAssets setWebVersion(String webVersion) {
            this.webVersion = webVersion;
            return this;
        }
        public String getWebVersion() {
            return this.webVersion;
        }

    }

    public static class ListDiscoveryAssetsResponseBodyPageInfo extends TeaModel {
        /**
         * <p>The number of entries on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("Count")
        public Integer count;

        /**
         * <p>The current page number.</p>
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
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        @NameInMap("TotalCount")
        public Integer totalCount;

        public static ListDiscoveryAssetsResponseBodyPageInfo build(java.util.Map<String, ?> map) throws Exception {
            ListDiscoveryAssetsResponseBodyPageInfo self = new ListDiscoveryAssetsResponseBodyPageInfo();
            return TeaModel.build(map, self);
        }

        public ListDiscoveryAssetsResponseBodyPageInfo setCount(Integer count) {
            this.count = count;
            return this;
        }
        public Integer getCount() {
            return this.count;
        }

        public ListDiscoveryAssetsResponseBodyPageInfo setCurrentPage(Integer currentPage) {
            this.currentPage = currentPage;
            return this;
        }
        public Integer getCurrentPage() {
            return this.currentPage;
        }

        public ListDiscoveryAssetsResponseBodyPageInfo setPageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Integer getPageSize() {
            return this.pageSize;
        }

        public ListDiscoveryAssetsResponseBodyPageInfo setTotalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }
        public Integer getTotalCount() {
            return this.totalCount;
        }

    }

}
