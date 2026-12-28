// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class DeleteCustomizedVoiceResponseBody extends TeaModel {
    /**
     * <p>The response data.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;VoiceId&quot;: &quot;Voice-HHbRLBAlZ&quot;}</p>
     */
    @NameInMap("Data")
    public DeleteCustomizedVoiceResponseBodyData data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p><strong><strong><strong>3B-0E1A-586A-AC29-742247</strong></strong></strong></p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the call is successful.</p>
     * <ul>
     * <li>true: The call succeeded.</li>
     * <li>false: The call failed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static DeleteCustomizedVoiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomizedVoiceResponseBody self = new DeleteCustomizedVoiceResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteCustomizedVoiceResponseBody setData(DeleteCustomizedVoiceResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteCustomizedVoiceResponseBodyData getData() {
        return this.data;
    }

    public DeleteCustomizedVoiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteCustomizedVoiceResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteCustomizedVoiceResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the deleted voice clone.</p>
         * 
         * <strong>example:</strong>
         * <p>Voice-HHbRLBAlZ</p>
         */
        @NameInMap("VoiceId")
        public String voiceId;

        public static DeleteCustomizedVoiceResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteCustomizedVoiceResponseBodyData self = new DeleteCustomizedVoiceResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteCustomizedVoiceResponseBodyData setVoiceId(String voiceId) {
            this.voiceId = voiceId;
            return this;
        }
        public String getVoiceId() {
            return this.voiceId;
        }

    }

}
