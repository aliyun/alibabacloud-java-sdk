// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class CreateSitePairResponseBody extends TeaModel {
    /**
     * <p>The return code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The error message.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the primary site.</p>
     * 
     * <strong>example:</strong>
     * <p>si-0001jntih0phb0i2w1ya</p>
     */
    @NameInMap("PrimarySiteId")
    public String primarySiteId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>D14F1EB0-30B7-5A38-92E7-C2D11077D5CA</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the secondary site.</p>
     * 
     * <strong>example:</strong>
     * <p>si-000imvpcegvbh6i5kd2u</p>
     */
    @NameInMap("SecondarySiteId")
    public String secondarySiteId;

    /**
     * <p>The site pair ID.</p>
     * 
     * <strong>example:</strong>
     * <p>s-000bvn4shsuhq4cph5i8</p>
     */
    @NameInMap("SitePairId")
    public String sitePairId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>True</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static CreateSitePairResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateSitePairResponseBody self = new CreateSitePairResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateSitePairResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateSitePairResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateSitePairResponseBody setPrimarySiteId(String primarySiteId) {
        this.primarySiteId = primarySiteId;
        return this;
    }
    public String getPrimarySiteId() {
        return this.primarySiteId;
    }

    public CreateSitePairResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateSitePairResponseBody setSecondarySiteId(String secondarySiteId) {
        this.secondarySiteId = secondarySiteId;
        return this;
    }
    public String getSecondarySiteId() {
        return this.secondarySiteId;
    }

    public CreateSitePairResponseBody setSitePairId(String sitePairId) {
        this.sitePairId = sitePairId;
        return this;
    }
    public String getSitePairId() {
        return this.sitePairId;
    }

    public CreateSitePairResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}
