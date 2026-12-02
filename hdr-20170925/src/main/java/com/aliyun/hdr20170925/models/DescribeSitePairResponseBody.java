// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class DescribeSitePairResponseBody extends TeaModel {
    /**
     * <p>The status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>1637293095</p>
     */
    @NameInMap("CreatedTime")
    public Long createdTime;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The primary site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>si-0001jntih0phb0i2w1ya</p>
     */
    @NameInMap("PrimarySiteId")
    public String primarySiteId;

    /**
     * <p>The primary site name.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou Zone F</p>
     */
    @NameInMap("PrimarySiteName")
    public String primarySiteName;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700F1972-16A2-5639-A937-D2A6D61557B8</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The secondary site ID.</p>
     * 
     * <strong>example:</strong>
     * <p>si-0007rvzart0a2wpup82m</p>
     */
    @NameInMap("SecondarySiteId")
    public String secondarySiteId;

    /**
     * <p>The secondary site name.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou Zone D</p>
     */
    @NameInMap("SecondarySiteName")
    public String secondarySiteName;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-000j6lhiuvdqakqa6k7l</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>The site pair type.</p>
     * 
     * <strong>example:</strong>
     * <p>cloud2cloud</p>
     */
    @NameInMap("SitePairType")
    public String sitePairType;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The version number.</p>
     * 
     * <strong>example:</strong>
     * <p>3.7.3</p>
     */
    @NameInMap("Version")
    public String version;

    public static DescribeSitePairResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeSitePairResponseBody self = new DescribeSitePairResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeSitePairResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DescribeSitePairResponseBody setCreatedTime(Long createdTime) {
        this.createdTime = createdTime;
        return this;
    }
    public Long getCreatedTime() {
        return this.createdTime;
    }

    public DescribeSitePairResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DescribeSitePairResponseBody setPrimarySiteId(String primarySiteId) {
        this.primarySiteId = primarySiteId;
        return this;
    }
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    public DescribeSitePairResponseBody setPrimarySiteName(String primarySiteName) {
        this.primarySiteName = primarySiteName;
        return this;
    }
    public String getPrimarySiteName() {
        return this.primarySiteName;
    }

    public DescribeSitePairResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeSitePairResponseBody setSecondarySiteId(String secondarySiteId) {
        this.secondarySiteId = secondarySiteId;
        return this;
    }
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    public DescribeSitePairResponseBody setSecondarySiteName(String secondarySiteName) {
        this.secondarySiteName = secondarySiteName;
        return this;
    }
    public String getSecondarySiteName() {
        return this.secondarySiteName;
    }

    public DescribeSitePairResponseBody setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public DescribeSitePairResponseBody setSitePairType(String sitePairType) {
        this.sitePairType = sitePairType;
        return this;
    }
    public String getSitePairType() {
        return this.sitePairType;
    }

    public DescribeSitePairResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public DescribeSitePairResponseBody setVersion(String version) {
        this.version = version;
        return this;
    }
    public String getVersion() {
        return this.version;
    }

}
