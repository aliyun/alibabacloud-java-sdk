// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class FinishAttachmentsUploadTaskResponseBody extends TeaModel {
    /**
     * <p>The upload confirmation result object.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{}</p>
     */
    @NameInMap("data")
    public FinishAttachmentsUploadTaskResponseBodyData data;

    /**
     * <p>The request ID. You can use this ID to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static FinishAttachmentsUploadTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FinishAttachmentsUploadTaskResponseBody self = new FinishAttachmentsUploadTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public FinishAttachmentsUploadTaskResponseBody setData(FinishAttachmentsUploadTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public FinishAttachmentsUploadTaskResponseBodyData getData() {
        return this.data;
    }

    public FinishAttachmentsUploadTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FinishAttachmentsUploadTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class FinishAttachmentsUploadTaskResponseBodyData extends TeaModel {
        public static FinishAttachmentsUploadTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            FinishAttachmentsUploadTaskResponseBodyData self = new FinishAttachmentsUploadTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

    }

}
