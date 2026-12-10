// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class ItemsEngineConfigsValue extends TeaModel {
    /**
     * <p>The preview of the complete startup command generated for the current model based on the selected specification and inference engine. This is for display purposes only. DirectCommand is submitted only when the user explicitly overrides the command.</p>
     * 
     * <strong>example:</strong>
     * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
     */
    @NameInMap("CommandPreview")
    public String commandPreview;

    /**
     * <p>The explicitly overridden model startup command. This parameter is empty if not configured.</p>
     * 
     * <strong>example:</strong>
     * <p>vllm serve /model/Qwen3-32B --tensor-parallel-size 4 --port 5000</p>
     */
    @NameInMap("DirectCommand")
    public String directCommand;

    /**
     * <p>The default model parameters for the inference engine. The case of business keys and the value types of nested JSON are preserved.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;--max-model-len&quot;:32768}</p>
     */
    @NameInMap("ModelParams")
    public java.util.Map<String, ?> modelParams;

    public static ItemsEngineConfigsValue build(java.util.Map<String, ?> map) throws Exception {
        ItemsEngineConfigsValue self = new ItemsEngineConfigsValue();
        return TeaModel.build(map, self);
    }

    public ItemsEngineConfigsValue setCommandPreview(String commandPreview) {
        this.commandPreview = commandPreview;
        return this;
    }
    public String getCommandPreview() {
        return this.commandPreview;
    }

    public ItemsEngineConfigsValue setDirectCommand(String directCommand) {
        this.directCommand = directCommand;
        return this;
    }
    public String getDirectCommand() {
        return this.directCommand;
    }

    public ItemsEngineConfigsValue setModelParams(java.util.Map<String, ?> modelParams) {
        this.modelParams = modelParams;
        return this;
    }
    public java.util.Map<String, ?> getModelParams() {
        return this.modelParams;
    }

}
