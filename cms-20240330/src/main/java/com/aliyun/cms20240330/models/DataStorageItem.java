// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DataStorageItem extends TeaModel {
    /**
     * <p>The category of the stored data. For example, trace indicates Tracing Analysis data, and metric indicates metric data.</p>
     * 
     * <strong>example:</strong>
     * <p>trace</p>
     */
    @NameInMap("dataType")
    public String dataType;

    /**
     * <p>The name of the Simple Log Service (SLS) project to which the data belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>proj-xtrace-xxxxx</p>
     */
    @NameInMap("project")
    public String project;

    /**
     * <p>The ID of the region where the storage project is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The name of the store, which represents the name of a Logstore or Metricstore. The storage type is specified by storeType.</p>
     * 
     * <strong>example:</strong>
     * <p>logstore-tracing</p>
     */
    @NameInMap("storeName")
    public String storeName;

    /**
     * <p>The storage type. For example, logStore indicates a Logstore, and metricStore indicates a Metricstore.</p>
     * 
     * <strong>example:</strong>
     * <p>logStore</p>
     */
    @NameInMap("storeType")
    public String storeType;

    public static DataStorageItem build(java.util.Map<String, ?> map) throws Exception {
        DataStorageItem self = new DataStorageItem();
        return TeaModel.build(map, self);
    }

    public DataStorageItem setDataType(String dataType) {
        this.dataType = dataType;
        return this;
    }
    public String getDataType() {
        return this.dataType;
    }

    public DataStorageItem setProject(String project) {
        this.project = project;
        return this;
    }
    public String getProject() {
        return this.project;
    }

    public DataStorageItem setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DataStorageItem setStoreName(String storeName) {
        this.storeName = storeName;
        return this;
    }
    public String getStoreName() {
        return this.storeName;
    }

    public DataStorageItem setStoreType(String storeType) {
        this.storeType = storeType;
        return this;
    }
    public String getStoreType() {
        return this.storeType;
    }

}
