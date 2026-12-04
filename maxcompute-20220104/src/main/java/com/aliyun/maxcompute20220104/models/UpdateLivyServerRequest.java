// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateLivyServerRequest extends TeaModel {
    /**
     * <p>The failure cause recorded when the target state is Failed.</p>
     * 
     * <strong>example:</strong>
     * <p>Livy server startup failed.</p>
     */
    @NameInMap("errMsg")
    public String errMsg;

    /**
     * <p>The target state. Terminated indicates stopping the server, Restarting indicates restarting the server, and Failed indicates marking the server as failed. Only servers in the Terminated or Failed state can be restarted.</p>
     * 
     * <strong>example:</strong>
     * <p>Terminated</p>
     */
    @NameInMap("status")
    public String status;

    public static UpdateLivyServerRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateLivyServerRequest self = new UpdateLivyServerRequest();
        return TeaModel.build(map, self);
    }

    public UpdateLivyServerRequest setErrMsg(String errMsg) {
        this.errMsg = errMsg;
        return this;
    }
    public String getErrMsg() {
        return this.errMsg;
    }

    public UpdateLivyServerRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}
