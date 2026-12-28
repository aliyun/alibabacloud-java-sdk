// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class DeleteCustomizedVoiceRequest extends TeaModel {
    /**
     * <p>The ID of the voice clone to delete.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Voice-HHbRLBAlZ</p>
     */
    @NameInMap("VoiceId")
    public String voiceId;

    public static DeleteCustomizedVoiceRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteCustomizedVoiceRequest self = new DeleteCustomizedVoiceRequest();
        return TeaModel.build(map, self);
    }

    public DeleteCustomizedVoiceRequest setVoiceId(String voiceId) {
        this.voiceId = voiceId;
        return this;
    }
    public String getVoiceId() {
        return this.voiceId;
    }

}
