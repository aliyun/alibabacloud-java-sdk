// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.promotion20161220.models;

import com.aliyun.tea.*;

public class SaveCodeCommonUseLogRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("codeId")
    public Long codeId;

    @NameInMap("memo")
    public String memo;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("usedAliyunId")
    public Long usedAliyunId;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("usedScene")
    public String usedScene;

    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("usedTime")
    public String usedTime;

    public static SaveCodeCommonUseLogRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveCodeCommonUseLogRequest self = new SaveCodeCommonUseLogRequest();
        return TeaModel.build(map, self);
    }

    public SaveCodeCommonUseLogRequest setCodeId(Long codeId) {
        this.codeId = codeId;
        return this;
    }
    public Long getCodeId() {
        return this.codeId;
    }

    public SaveCodeCommonUseLogRequest setMemo(String memo) {
        this.memo = memo;
        return this;
    }
    public String getMemo() {
        return this.memo;
    }

    public SaveCodeCommonUseLogRequest setUsedAliyunId(Long usedAliyunId) {
        this.usedAliyunId = usedAliyunId;
        return this;
    }
    public Long getUsedAliyunId() {
        return this.usedAliyunId;
    }

    public SaveCodeCommonUseLogRequest setUsedScene(String usedScene) {
        this.usedScene = usedScene;
        return this;
    }
    public String getUsedScene() {
        return this.usedScene;
    }

    public SaveCodeCommonUseLogRequest setUsedTime(String usedTime) {
        this.usedTime = usedTime;
        return this;
    }
    public String getUsedTime() {
        return this.usedTime;
    }

}
