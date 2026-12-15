// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListLogtailPipelineConfigRequest extends TeaModel {
    /**
     * <p>The name of the pipeline configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>logtail-config-sample</p>
     */
    @NameInMap("configName")
    public String configName;

    /**
     * <p>Specifies the type of configuration to query.</p>
     * 
     * <strong>example:</strong>
     * <p>audit</p>
     */
    @NameInMap("configType")
    public String configType;

    /**
     * <p>The name of the Logstore.</p>
     * 
     * <strong>example:</strong>
     * <p>test-logstore</p>
     */
    @NameInMap("logstoreName")
    public String logstoreName;

    /**
     * <p>The offset.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Long offset;

    /**
     * <p>The number of pipeline configurations per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("size")
    public Long size;

    public static ListLogtailPipelineConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLogtailPipelineConfigRequest self = new ListLogtailPipelineConfigRequest();
        return TeaModel.build(map, self);
    }

    public ListLogtailPipelineConfigRequest setConfigName(String configName) {
        this.configName = configName;
        return this;
    }
    public String getConfigName() {
        return this.configName;
    }

    public ListLogtailPipelineConfigRequest setConfigType(String configType) {
        this.configType = configType;
        return this;
    }
    public String getConfigType() {
        return this.configType;
    }

    public ListLogtailPipelineConfigRequest setLogstoreName(String logstoreName) {
        this.logstoreName = logstoreName;
        return this;
    }
    public String getLogstoreName() {
        return this.logstoreName;
    }

    public ListLogtailPipelineConfigRequest setOffset(Long offset) {
        this.offset = offset;
        return this;
    }
    public Long getOffset() {
        return this.offset;
    }

    public ListLogtailPipelineConfigRequest setSize(Long size) {
        this.size = size;
        return this;
    }
    public Long getSize() {
        return this.size;
    }

}
