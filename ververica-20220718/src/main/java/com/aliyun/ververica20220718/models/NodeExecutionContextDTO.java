// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class NodeExecutionContextDTO extends TeaModel {
    /**
     * <p>The context key-value pairs passed during workflow node execution.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workflowId&quot;:&quot;00112233-4455-4677-8899-aabbccddeeff&quot;,&quot;workflowInstanceId&quot;:&quot;11223344-5566-4788-99aa-bbccddeeff00&quot;,&quot;scheduleTime&quot;:&quot;20261109120000&quot;,&quot;partitionGranularity&quot;:&quot;{&quot;interval&quot;:&quot;1&quot;,&quot;timeUnit&quot;:&quot;MINUTE&quot;}&quot;}</p>
     */
    @NameInMap("context")
    public java.util.Map<String, String> context;

    public static NodeExecutionContextDTO build(java.util.Map<String, ?> map) throws Exception {
        NodeExecutionContextDTO self = new NodeExecutionContextDTO();
        return TeaModel.build(map, self);
    }

    public NodeExecutionContextDTO setContext(java.util.Map<String, String> context) {
        this.context = context;
        return this;
    }
    public java.util.Map<String, String> getContext() {
        return this.context;
    }

}
