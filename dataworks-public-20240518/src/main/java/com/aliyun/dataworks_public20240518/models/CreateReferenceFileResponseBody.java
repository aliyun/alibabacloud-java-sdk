// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateReferenceFileResponseBody extends TeaModel {
    /**
     * <p>The BFF response code. The string <code>200</code> indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The reference file for which the upload task has been accepted.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;FileName&quot;:&quot;knowledge.md&quot;}</p>
     */
    @NameInMap("Data")
    public CreateReferenceFileResponseBodyData data;

    /**
     * <p>The description of the BFF request result. This parameter may be empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("Message")
    public String message;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0000-ABCD-1234</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateReferenceFileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateReferenceFileResponseBody self = new CreateReferenceFileResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateReferenceFileResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateReferenceFileResponseBody setData(CreateReferenceFileResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateReferenceFileResponseBodyData getData() {
        return this.data;
    }

    public CreateReferenceFileResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateReferenceFileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateReferenceFileResponseBodyData extends TeaModel {
        /**
         * <p>The name of the file for which the upload task has been accepted. You must query the final upload status.</p>
         * 
         * <strong>example:</strong>
         * <p>knowledge.md</p>
         */
        @NameInMap("FileName")
        public String fileName;

        public static CreateReferenceFileResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateReferenceFileResponseBodyData self = new CreateReferenceFileResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateReferenceFileResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

    }

}
