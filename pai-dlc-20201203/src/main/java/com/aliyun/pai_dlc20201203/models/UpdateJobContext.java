// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class UpdateJobContext extends TeaModel {
    /**
     * <p>The array of UpdateJob asynchronous operation records. Only the most recent record of each operation type is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *     {
     *         &quot;Status&quot;: &quot;Succeeded&quot;,
     *         &quot;Field&quot;: &quot;HotReplace&quot;,
     *         &quot;OperationId&quot;: &quot;operxxx&quot;,
     *         &quot;ReasonMessage&quot;: &quot;&quot;,
     *         &quot;ExpectedValue&quot;: &quot;[&quot;dlcxxx-master-0&quot;,&quot;dlcxxx-worker-0&quot;]&quot;,
     *         &quot;ReasonCode&quot;: &quot;Completed&quot;
     *     }
     * ]</p>
     */
    @NameInMap("UpdateJobFields")
    public java.util.List<UpdateJobField> updateJobFields;

    public static UpdateJobContext build(java.util.Map<String, ?> map) throws Exception {
        UpdateJobContext self = new UpdateJobContext();
        return TeaModel.build(map, self);
    }

    public UpdateJobContext setUpdateJobFields(java.util.List<UpdateJobField> updateJobFields) {
        this.updateJobFields = updateJobFields;
        return this;
    }
    public java.util.List<UpdateJobField> getUpdateJobFields() {
        return this.updateJobFields;
    }

}
