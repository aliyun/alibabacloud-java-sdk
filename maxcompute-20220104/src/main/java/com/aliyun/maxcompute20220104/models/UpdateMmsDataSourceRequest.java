// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateMmsDataSourceRequest extends TeaModel {
    /**
     * <p>The type of update operation. Valid values:</p>
     * <ul>
     * <li>UPDATE_CONFIG: Updates the data source configuration.</li>
     * <li>START: Starts the data source instance.</li>
     * <li>STOP: Stops the data source instance.</li>
     * <li>RENAME: Renames the data source.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UPDATE_CONFIG</p>
     */
    @NameInMap("action")
    public String action;

    /**
     * <p>The data source configuration. Configuration items vary depending on the data source.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;mc.sql.hints&quot;:{&quot;odps.sql.decimal.odps2&quot;:true}}</p>
     */
    @NameInMap("config")
    public java.util.Map<String, ?> config;

    /**
     * <p>The new name of the data source.</p>
     * 
     * <strong>example:</strong>
     * <p>dept1</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>Specifies whether to test the data source configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("test")
    public Boolean test;

    public static UpdateMmsDataSourceRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMmsDataSourceRequest self = new UpdateMmsDataSourceRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMmsDataSourceRequest setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public UpdateMmsDataSourceRequest setConfig(java.util.Map<String, ?> config) {
        this.config = config;
        return this;
    }
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    public UpdateMmsDataSourceRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateMmsDataSourceRequest setTest(Boolean test) {
        this.test = test;
        return this;
    }
    public Boolean getTest() {
        return this.test;
    }

}
