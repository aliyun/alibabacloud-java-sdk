// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeKubernetesVersionMetadataResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public java.util.List<DescribeKubernetesVersionMetadataResponseBody> body;

    public static DescribeKubernetesVersionMetadataResponse build(java.util.Map<String, ?> map) throws Exception {
        DescribeKubernetesVersionMetadataResponse self = new DescribeKubernetesVersionMetadataResponse();
        return TeaModel.build(map, self);
    }

    public DescribeKubernetesVersionMetadataResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DescribeKubernetesVersionMetadataResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DescribeKubernetesVersionMetadataResponse setBody(java.util.List<DescribeKubernetesVersionMetadataResponseBody> body) {
        this.body = body;
        return this;
    }
    public java.util.List<DescribeKubernetesVersionMetadataResponseBody> getBody() {
        return this.body;
    }

    public static class DescribeKubernetesVersionMetadataResponseBodyImages extends TeaModel {
        /**
         * <p>The image architecture.</p>
         * 
         * <strong>example:</strong>
         * <p>x86_64</p>
         */
        @NameInMap("architecture")
        public String architecture;

        /**
         * <p>The image category. Valid values:</p>
         * <ul>
         * <li><code>system</code>: Public images.</li>
         * <li><code>self</code>: Custom images.</li>
         * <li><code>others</code>: Shared images.</li>
         * <li><code>marketplace</code>: Alibaba Cloud Marketplace images.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>system</p>
         */
        @NameInMap("image_category")
        public String imageCategory;

        /**
         * <p>The image ID.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun_3_x64_20G_alibase_20241218.vhd</p>
         */
        @NameInMap("image_id")
        public String imageId;

        /**
         * <p>The image name.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Linux 3.2104</p>
         */
        @NameInMap("image_name")
        public String imageName;

        /**
         * <p>The operating system distribution type. We recommend that you use this field to specify the node operating system. Valid values:</p>
         * <ul>
         * <li><code>CentOS</code></li>
         * <li><code>AliyunLinux</code></li>
         * <li><code>AliyunLinux Qboot</code></li>
         * <li><code>AliyunLinuxUEFI</code></li>
         * <li><code>AliyunLinux3</code></li>
         * <li><code>Windows</code></li>
         * <li><code>WindowsCore</code></li>
         * <li><code>AliyunLinux3Arm64</code></li>
         * <li><code>ContainerOS</code></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AliyunLinux3</p>
         */
        @NameInMap("image_type")
        public String imageType;

        /**
         * <p>The operating system type. Valid values:</p>
         * <ul>
         * <li><code>Windows</code></li>
         * <li><code>Linux</code></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Linux</p>
         */
        @NameInMap("os_type")
        public String osType;

        /**
         * <p>The image version.</p>
         * 
         * <strong>example:</strong>
         * <p>3.2104</p>
         */
        @NameInMap("os_version")
        public String osVersion;

        /**
         * <p>The operating system platform. Valid values:</p>
         * <ul>
         * <li><code>AliyunLinux</code></li>
         * <li><code>CentOS</code></li>
         * <li><code>Windows</code></li>
         * <li><code>WindowsCore</code></li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AliyunLinux</p>
         */
        @NameInMap("platform")
        public String platform;

        public static DescribeKubernetesVersionMetadataResponseBodyImages build(java.util.Map<String, ?> map) throws Exception {
            DescribeKubernetesVersionMetadataResponseBodyImages self = new DescribeKubernetesVersionMetadataResponseBodyImages();
            return TeaModel.build(map, self);
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setArchitecture(String architecture) {
            this.architecture = architecture;
            return this;
        }
        public String getArchitecture() {
            return this.architecture;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setImageCategory(String imageCategory) {
            this.imageCategory = imageCategory;
            return this;
        }
        public String getImageCategory() {
            return this.imageCategory;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setImageId(String imageId) {
            this.imageId = imageId;
            return this;
        }
        public String getImageId() {
            return this.imageId;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setImageName(String imageName) {
            this.imageName = imageName;
            return this;
        }
        public String getImageName() {
            return this.imageName;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setImageType(String imageType) {
            this.imageType = imageType;
            return this;
        }
        public String getImageType() {
            return this.imageType;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setOsType(String osType) {
            this.osType = osType;
            return this;
        }
        public String getOsType() {
            return this.osType;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setOsVersion(String osVersion) {
            this.osVersion = osVersion;
            return this;
        }
        public String getOsVersion() {
            return this.osVersion;
        }

        public DescribeKubernetesVersionMetadataResponseBodyImages setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

    }

    public static class DescribeKubernetesVersionMetadataResponseBody extends TeaModel {
        /**
         * <p>The features of the Kubernetes version.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;AnyAZ&quot;: true,
         *       &quot;ChargeType&quot;: &quot;PostPaid&quot;
         * }</p>
         */
        @NameInMap("capabilities")
        public java.util.Map<String, ?> capabilities;

        /**
         * <p>Indicates whether the Kubernetes version can be used to create clusters.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("creatable")
        public Boolean creatable;

        /**
         * <p>The expiration time of the Kubernetes version, in ISO 8601 format with time zone information.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-30T00:00:00Z</p>
         */
        @NameInMap("expiration_date")
        public String expirationDate;

        /**
         * <p>The expiration time of the extended support for the Kubernetes version, in ISO 8601 UTC format, such as 2026-04-30T00:00:00Z. An empty value indicates that extended support is not provided for this version.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-04-30T00:00:00Z</p>
         */
        @NameInMap("extended_expiration_date")
        public String extendedExpirationDate;

        /**
         * <p>The list of system images.</p>
         */
        @NameInMap("images")
        public java.util.List<DescribeKubernetesVersionMetadataResponseBodyImages> images;

        /**
         * <p>The metadata of the Kubernetes version.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;KubernetesVersion&quot;: &quot;1.31.1-aliyun.1&quot;,
         *       &quot;SubClass&quot;: &quot;default&quot;,
         *       &quot;ServiceCIDR&quot;: &quot;&quot;
         * }</p>
         */
        @NameInMap("meta_data")
        public java.util.Map<String, ?> metaData;

        /**
         * <p>The release time of the Kubernetes version, in ISO 8601 format with time zone information.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-01-30T00:00:00Z</p>
         */
        @NameInMap("release_date")
        public String releaseDate;

        /**
         * <p>The container runtime configurations.</p>
         */
        @NameInMap("runtimes")
        public java.util.List<Runtime> runtimes;

        /**
         * <p>The support policy required to obtain this patch version. The value is case-sensitive. Valid values:</p>
         * <ul>
         * <li>Standard: Standard patch version.</li>
         * <li>Extended: Patch version exclusive to the extended support period, which includes backported CVE and critical bug fixes. Only clusters with extended support enabled can be upgraded to this version.</li>
         * </ul>
         * <p>This field always has a value. It shares the same name and value range as the support_policy of the cluster. You can directly compare the policy enabled for the cluster with the policy required for this version.</p>
         * 
         * <strong>example:</strong>
         * <p>Extended</p>
         */
        @NameInMap("support_policy")
        public String supportPolicy;

        /**
         * <p>The list of upgradable versions.</p>
         */
        @NameInMap("upgradable_versions")
        public java.util.List<String> upgradableVersions;

        /**
         * <p>The Kubernetes version released by ACK. For more information about versions, see <a href="https://help.aliyun.com/document_detail/185269.html">Kubernetes version release overview</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>1.31.1-aliyun.1</p>
         */
        @NameInMap("version")
        public String version;

        public static DescribeKubernetesVersionMetadataResponseBody build(java.util.Map<String, ?> map) throws Exception {
            DescribeKubernetesVersionMetadataResponseBody self = new DescribeKubernetesVersionMetadataResponseBody();
            return TeaModel.build(map, self);
        }

        public DescribeKubernetesVersionMetadataResponseBody setCapabilities(java.util.Map<String, ?> capabilities) {
            this.capabilities = capabilities;
            return this;
        }
        public java.util.Map<String, ?> getCapabilities() {
            return this.capabilities;
        }

        public DescribeKubernetesVersionMetadataResponseBody setCreatable(Boolean creatable) {
            this.creatable = creatable;
            return this;
        }
        public Boolean getCreatable() {
            return this.creatable;
        }

        public DescribeKubernetesVersionMetadataResponseBody setExpirationDate(String expirationDate) {
            this.expirationDate = expirationDate;
            return this;
        }
        public String getExpirationDate() {
            return this.expirationDate;
        }

        public DescribeKubernetesVersionMetadataResponseBody setExtendedExpirationDate(String extendedExpirationDate) {
            this.extendedExpirationDate = extendedExpirationDate;
            return this;
        }
        public String getExtendedExpirationDate() {
            return this.extendedExpirationDate;
        }

        public DescribeKubernetesVersionMetadataResponseBody setImages(java.util.List<DescribeKubernetesVersionMetadataResponseBodyImages> images) {
            this.images = images;
            return this;
        }
        public java.util.List<DescribeKubernetesVersionMetadataResponseBodyImages> getImages() {
            return this.images;
        }

        public DescribeKubernetesVersionMetadataResponseBody setMetaData(java.util.Map<String, ?> metaData) {
            this.metaData = metaData;
            return this;
        }
        public java.util.Map<String, ?> getMetaData() {
            return this.metaData;
        }

        public DescribeKubernetesVersionMetadataResponseBody setReleaseDate(String releaseDate) {
            this.releaseDate = releaseDate;
            return this;
        }
        public String getReleaseDate() {
            return this.releaseDate;
        }

        public DescribeKubernetesVersionMetadataResponseBody setRuntimes(java.util.List<Runtime> runtimes) {
            this.runtimes = runtimes;
            return this;
        }
        public java.util.List<Runtime> getRuntimes() {
            return this.runtimes;
        }

        public DescribeKubernetesVersionMetadataResponseBody setSupportPolicy(String supportPolicy) {
            this.supportPolicy = supportPolicy;
            return this;
        }
        public String getSupportPolicy() {
            return this.supportPolicy;
        }

        public DescribeKubernetesVersionMetadataResponseBody setUpgradableVersions(java.util.List<String> upgradableVersions) {
            this.upgradableVersions = upgradableVersions;
            return this;
        }
        public java.util.List<String> getUpgradableVersions() {
            return this.upgradableVersions;
        }

        public DescribeKubernetesVersionMetadataResponseBody setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

}
