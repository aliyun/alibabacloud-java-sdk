// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class SetImageSensitiveFileStatusResponseBody extends TeaModel {
    /**
     * <p>The HTTP status code.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("Code")
    public String code;

    /**
     * <p>The response data.</p>
     */
    @NameInMap("Data")
    public SetImageSensitiveFileStatusResponseBodyData data;

    /**
     * <p>The message returned for the request.</p>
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
     * <p>20456DD5-5CBF-5015-9173-12CA4246****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the call was successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The call was successful.</li>
     * <li><strong>false</strong>: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SetImageSensitiveFileStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetImageSensitiveFileStatusResponseBody self = new SetImageSensitiveFileStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public SetImageSensitiveFileStatusResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public SetImageSensitiveFileStatusResponseBody setData(SetImageSensitiveFileStatusResponseBodyData data) {
        this.data = data;
        return this;
    }
    public SetImageSensitiveFileStatusResponseBodyData getData() {
        return this.data;
    }

    public SetImageSensitiveFileStatusResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public SetImageSensitiveFileStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SetImageSensitiveFileStatusResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class SetImageSensitiveFileStatusResponseBodyData extends TeaModel {
        /**
         * <p>The database primary key ID.</p>
         * 
         * <strong>example:</strong>
         * <p>18551</p>
         */
        @NameInMap("Id")
        public Long id;

        public static SetImageSensitiveFileStatusResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            SetImageSensitiveFileStatusResponseBodyData self = new SetImageSensitiveFileStatusResponseBodyData();
            return TeaModel.build(map, self);
        }

        public SetImageSensitiveFileStatusResponseBodyData setId(Long id) {
            this.id = id;
            return this;
        }
        public Long getId() {
            return this.id;
        }

    }

}
