// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetDatasetResponseBody extends TeaModel {
    /**
     * <p>The name of the agent space.</p>
     * 
     * <strong>example:</strong>
     * <p>sop-agent</p>
     */
    @NameInMap("agentSpace")
    public String agentSpace;

    /**
     * <p>The snapshot information of the open-source license and source attribution when copied from the data marketplace.</p>
     */
    @NameInMap("attribution")
    public GetDatasetResponseBodyAttribution attribution;

    /**
     * <p>The time when the resource was created, in RFC 3339 format.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-15T10:30:00Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The name of the dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>product_faq_dataset</p>
     */
    @NameInMap("datasetName")
    public String datasetName;

    /**
     * <p>The description of the dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>Product FAQ dataset for semantic search</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>Indicates whether the dataset is added to favorites.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("isFavorite")
    public Boolean isFavorite;

    /**
     * <p>The labels of the dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;Agent&quot;: [&quot;Member Marketing&quot;]
     * }</p>
     */
    @NameInMap("labels")
    public java.util.Map<String, java.util.List<String>> labels;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D17DE39E-6C62-50E3-9EB7-FDE41BB0D43D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The table schema of the dataset.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *     &quot;field1&quot;: {
     *         &quot;chn&quot;: false,
     *         &quot;embedding&quot;: null,
     *         &quot;jsonKeys&quot;: {
     *             &quot;test&quot;: {
     *                 &quot;chn&quot;: true,
     *                 &quot;type&quot;: &quot;text&quot;
     *             }
     *         },
     *         &quot;type&quot;: &quot;json&quot;
     *     }
     * }</p>
     */
    @NameInMap("schema")
    public java.util.Map<String, IndexKey> schema;

    /**
     * <p>The data retention period in days.</p>
     * 
     * <strong>example:</strong>
     * <p>7</p>
     */
    @NameInMap("ttlDays")
    public Integer ttlDays;

    /**
     * <p>The time when the resource was last updated, in RFC 3339 format.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
     * 
     * <strong>example:</strong>
     * <p>2026-06-15T11:20:00Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static GetDatasetResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDatasetResponseBody self = new GetDatasetResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDatasetResponseBody setAgentSpace(String agentSpace) {
        this.agentSpace = agentSpace;
        return this;
    }
    public String getAgentSpace() {
        return this.agentSpace;
    }

    public GetDatasetResponseBody setAttribution(GetDatasetResponseBodyAttribution attribution) {
        this.attribution = attribution;
        return this;
    }
    public GetDatasetResponseBodyAttribution getAttribution() {
        return this.attribution;
    }

    public GetDatasetResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetDatasetResponseBody setDatasetName(String datasetName) {
        this.datasetName = datasetName;
        return this;
    }
    public String getDatasetName() {
        return this.datasetName;
    }

    public GetDatasetResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetDatasetResponseBody setIsFavorite(Boolean isFavorite) {
        this.isFavorite = isFavorite;
        return this;
    }
    public Boolean getIsFavorite() {
        return this.isFavorite;
    }

    public GetDatasetResponseBody setLabels(java.util.Map<String, java.util.List<String>> labels) {
        this.labels = labels;
        return this;
    }
    public java.util.Map<String, java.util.List<String>> getLabels() {
        return this.labels;
    }

    public GetDatasetResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetDatasetResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDatasetResponseBody setSchema(java.util.Map<String, IndexKey> schema) {
        this.schema = schema;
        return this;
    }
    public java.util.Map<String, IndexKey> getSchema() {
        return this.schema;
    }

    public GetDatasetResponseBody setTtlDays(Integer ttlDays) {
        this.ttlDays = ttlDays;
        return this;
    }
    public Integer getTtlDays() {
        return this.ttlDays;
    }

    public GetDatasetResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static class GetDatasetResponseBodyAttribution extends TeaModel {
        /**
         * <p>The author or publisher of the dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>Datacurve AI</p>
         */
        @NameInMap("author")
        public String author;

        /**
         * <p>The ID of the source entry in the data marketplace.</p>
         * 
         * <strong>example:</strong>
         * <p>deepswe</p>
         */
        @NameInMap("catalogId")
        public String catalogId;

        /**
         * <p>The SPDX identifier of the open-source license.</p>
         * 
         * <strong>example:</strong>
         * <p>Apache-2.0</p>
         */
        @NameInMap("license")
        public String license;

        /**
         * <p>The full text of the open-source license.</p>
         * 
         * <strong>example:</strong>
         * <p>Apache License, Version 2.0</p>
         */
        @NameInMap("licenseText")
        public String licenseText;

        /**
         * <p>The name of the source dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>DeepSWE</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The content of the open-source attribution notice.</p>
         * 
         * <strong>example:</strong>
         * <p>DeepSWE by Datacurve AI, licensed under Apache-2.0</p>
         */
        @NameInMap("notice")
        public String notice;

        /**
         * <p>The version identifier of the source dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21</p>
         */
        @NameInMap("releaseId")
        public String releaseId;

        /**
         * <p>The SHA-256 checksum of the source data package.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789abcdef0123456789abcdef0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("sha256")
        public String sha256;

        /**
         * <p>The URL of the upstream open-source repository.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://github.com/datacurve-ai/deep-swe">https://github.com/datacurve-ai/deep-swe</a></p>
         */
        @NameInMap("sourceUrl")
        public String sourceUrl;

        /**
         * <p>The variant identifier of the source dataset.</p>
         * 
         * <strong>example:</strong>
         * <p>sample-20</p>
         */
        @NameInMap("variantId")
        public String variantId;

        public static GetDatasetResponseBodyAttribution build(java.util.Map<String, ?> map) throws Exception {
            GetDatasetResponseBodyAttribution self = new GetDatasetResponseBodyAttribution();
            return TeaModel.build(map, self);
        }

        public GetDatasetResponseBodyAttribution setAuthor(String author) {
            this.author = author;
            return this;
        }
        public String getAuthor() {
            return this.author;
        }

        public GetDatasetResponseBodyAttribution setCatalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }
        public String getCatalogId() {
            return this.catalogId;
        }

        public GetDatasetResponseBodyAttribution setLicense(String license) {
            this.license = license;
            return this;
        }
        public String getLicense() {
            return this.license;
        }

        public GetDatasetResponseBodyAttribution setLicenseText(String licenseText) {
            this.licenseText = licenseText;
            return this;
        }
        public String getLicenseText() {
            return this.licenseText;
        }

        public GetDatasetResponseBodyAttribution setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetDatasetResponseBodyAttribution setNotice(String notice) {
            this.notice = notice;
            return this;
        }
        public String getNotice() {
            return this.notice;
        }

        public GetDatasetResponseBodyAttribution setReleaseId(String releaseId) {
            this.releaseId = releaseId;
            return this;
        }
        public String getReleaseId() {
            return this.releaseId;
        }

        public GetDatasetResponseBodyAttribution setSha256(String sha256) {
            this.sha256 = sha256;
            return this;
        }
        public String getSha256() {
            return this.sha256;
        }

        public GetDatasetResponseBodyAttribution setSourceUrl(String sourceUrl) {
            this.sourceUrl = sourceUrl;
            return this;
        }
        public String getSourceUrl() {
            return this.sourceUrl;
        }

        public GetDatasetResponseBodyAttribution setVariantId(String variantId) {
            this.variantId = variantId;
            return this;
        }
        public String getVariantId() {
            return this.variantId;
        }

    }

}
