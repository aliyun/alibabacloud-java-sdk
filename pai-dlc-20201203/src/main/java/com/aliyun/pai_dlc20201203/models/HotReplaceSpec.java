// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class HotReplaceSpec extends TeaModel {
    /**
     * <p>The list of pods to be replaced, such as dlcxxx-master-0 and dlcxxx-worker-1.</p>
     * 
     * <strong>example:</strong>
     * <p>[
     *   &quot;dlcxxx-master-0&quot;,
     *   &quot;dlcxxx-worker-0&quot;
     * ]</p>
     */
    @NameInMap("PodNames")
    public java.util.List<String> podNames;

    /**
     * <p>The timeout period for preparing standby resources. Default value: 600 seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("PreparationTimeoutSeconds")
    public Integer preparationTimeoutSeconds;

    public static HotReplaceSpec build(java.util.Map<String, ?> map) throws Exception {
        HotReplaceSpec self = new HotReplaceSpec();
        return TeaModel.build(map, self);
    }

    public HotReplaceSpec setPodNames(java.util.List<String> podNames) {
        this.podNames = podNames;
        return this;
    }
    public java.util.List<String> getPodNames() {
        return this.podNames;
    }

    public HotReplaceSpec setPreparationTimeoutSeconds(Integer preparationTimeoutSeconds) {
        this.preparationTimeoutSeconds = preparationTimeoutSeconds;
        return this;
    }
    public Integer getPreparationTimeoutSeconds() {
        return this.preparationTimeoutSeconds;
    }

}
