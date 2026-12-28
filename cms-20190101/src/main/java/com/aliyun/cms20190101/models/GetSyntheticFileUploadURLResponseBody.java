// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class GetSyntheticFileUploadURLResponseBody extends TeaModel {
    /**
     * <p>The file name corresponding to the upload URL. If a non-empty file name is provided, the server removes the extension and appends a UUID and a millisecond timestamp to generate this name.</p>
     * 
     * <strong>example:</strong>
     * <p>root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>F327B14E-7C6D-4912-A8F4-E9A12A7B5C63</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The OSS pre-signed URL used to upload the file. The URL is valid for 900 seconds. Use the <code>PUT</code> method to upload the file and set <code>Content-Type</code> to <code>application/x-www-form-urlencoded</code>. The example omits signature parameters. Use the complete temporary URL returned by the API operation for actual uploads.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example.com/uploads/root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000">https://example.com/uploads/root-ca_6fb87420-8de3-46c7-9a62-578adf053c11_1767225600000</a></p>
     */
    @NameInMap("UploadURL")
    public String uploadURL;

    public static GetSyntheticFileUploadURLResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSyntheticFileUploadURLResponseBody self = new GetSyntheticFileUploadURLResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSyntheticFileUploadURLResponseBody setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public GetSyntheticFileUploadURLResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSyntheticFileUploadURLResponseBody setUploadURL(String uploadURL) {
        this.uploadURL = uploadURL;
        return this;
    }
    public String getUploadURL() {
        return this.uploadURL;
    }

}
