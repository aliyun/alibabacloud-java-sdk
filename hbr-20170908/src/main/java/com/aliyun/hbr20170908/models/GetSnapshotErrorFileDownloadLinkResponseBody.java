// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hbr20170908.models;

import com.aliyun.tea.*;

public class GetSnapshotErrorFileDownloadLinkResponseBody extends TeaModel {
    /**
     * <p>The return code. A value of 200 indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The returned message. The value is typically successful if the request is successful, or the corresponding error message if an error occurs.</p>
     * 
     * <strong>example:</strong>
     * <p>successful</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-***-C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li>true: The request is successful.</li>
     * <li>false: The request failed.</li>
     * </ul>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The download URL of the error file. The URL is a signed temporary Object Storage Service (OSS) URL and is valid for 1 hour.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://a-hbr-temp-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/job-000***gb6_0.csv?Expires=1649406469&OSSAccessKeyId=LTAI************&Signature=26%2B***KU8%3D">https://a-hbr-temp-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/job-000***gb6_0.csv?Expires=1649406469&amp;OSSAccessKeyId=LTAI************&amp;Signature=26%2B***KU8%3D</a></p>
     */
    @NameInMap("Url")
    public String url;

    public static GetSnapshotErrorFileDownloadLinkResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSnapshotErrorFileDownloadLinkResponseBody self = new GetSnapshotErrorFileDownloadLinkResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSnapshotErrorFileDownloadLinkResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSnapshotErrorFileDownloadLinkResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSnapshotErrorFileDownloadLinkResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSnapshotErrorFileDownloadLinkResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public GetSnapshotErrorFileDownloadLinkResponseBody setUrl(String url) {
        this.url = url;
        return this;
    }
    public String getUrl() {
        return this.url;
    }

}
