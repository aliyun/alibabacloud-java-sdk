// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.umeng_push20220225.models;

import com.aliyun.tea.*;

public class ChannelProperties extends TeaModel {
    @NameInMap("channelActivity")
    public String channelActivity;

    @NameInMap("channelFcm")
    public String channelFcm;

    @NameInMap("harmonyChannelCategory")
    public String harmonyChannelCategory;

    @NameInMap("huaweiChannelCategory")
    public String huaweiChannelCategory;

    @NameInMap("huaweiChannelImportance")
    public String huaweiChannelImportance;

    /**
     * <strong>example:</strong>
     * <p>取值为&quot;NORMAL&quot;和&quot;HIGH&quot;,默认为”NORMAL”</p>
     */
    @NameInMap("huaweiMessageUrgency")
    public String huaweiMessageUrgency;

    @NameInMap("mainActivity")
    public String mainActivity;

    @NameInMap("oppoCategory")
    public String oppoCategory;

    @NameInMap("oppoChannelId")
    public String oppoChannelId;

    /**
     * <strong>example:</strong>
     * <p>{&quot;private_msg_template_id&quot;:&quot;oppo_template_id&quot;,&quot;private_title_parameters&quot;:{&quot;city&quot;:&quot;北京&quot;},&quot;private_content_parameters&quot;:{&quot;cityCode&quot;:123,&quot;userName&quot;:&quot;Tome&quot;}}</p>
     */
    @NameInMap("oppoMsgTemplate")
    public java.util.Map<String, ?> oppoMsgTemplate;

    @NameInMap("oppoNotifyLevel")
    public String oppoNotifyLevel;

    /**
     * <strong>example:</strong>
     * <p>&quot;true&quot; ,默认为&quot;false&quot;，可不填</p>
     */
    @NameInMap("useHuaweiMessage")
    public String useHuaweiMessage;

    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("useHuaweiPlainMessage")
    public String useHuaweiPlainMessage;

    /**
     * <strong>example:</strong>
     * <p>&quot;true&quot;,默认&quot;false&quot;</p>
     */
    @NameInMap("vivoAddBadge")
    public String vivoAddBadge;

    @NameInMap("vivoCategory")
    public String vivoCategory;

    @NameInMap("vivoPushMode")
    public String vivoPushMode;

    /**
     * <strong>example:</strong>
     * <p>发送模版消息时必填，此时vivoCategory不用填</p>
     */
    @NameInMap("vivoTemplateId")
    public String vivoTemplateId;

    /**
     * <strong>example:</strong>
     * <p>格式为{&quot;key1&quot;:&quot;v1&quot;,&quot;key2&quot;:&quot;v2&quot;}</p>
     */
    @NameInMap("vivoTemplateParams")
    public java.util.Map<String, ?> vivoTemplateParams;

    @NameInMap("xiaomiChannelId")
    public String xiaomiChannelId;

    /**
     * <strong>example:</strong>
     * <p>{&quot;template_id&quot;:&quot;abc&quot;,&quot;template_param&quot;:{&quot;name&quot;:&quot;lily&quot;}}</p>
     */
    @NameInMap("xiaomiExtraProperties")
    public java.util.Map<String, ?> xiaomiExtraProperties;

    public static ChannelProperties build(java.util.Map<String, ?> map) throws Exception {
        ChannelProperties self = new ChannelProperties();
        return TeaModel.build(map, self);
    }

    public ChannelProperties setChannelActivity(String channelActivity) {
        this.channelActivity = channelActivity;
        return this;
    }
    public String getChannelActivity() {
        return this.channelActivity;
    }

    public ChannelProperties setChannelFcm(String channelFcm) {
        this.channelFcm = channelFcm;
        return this;
    }
    public String getChannelFcm() {
        return this.channelFcm;
    }

    public ChannelProperties setHarmonyChannelCategory(String harmonyChannelCategory) {
        this.harmonyChannelCategory = harmonyChannelCategory;
        return this;
    }
    public String getHarmonyChannelCategory() {
        return this.harmonyChannelCategory;
    }

    public ChannelProperties setHuaweiChannelCategory(String huaweiChannelCategory) {
        this.huaweiChannelCategory = huaweiChannelCategory;
        return this;
    }
    public String getHuaweiChannelCategory() {
        return this.huaweiChannelCategory;
    }

    public ChannelProperties setHuaweiChannelImportance(String huaweiChannelImportance) {
        this.huaweiChannelImportance = huaweiChannelImportance;
        return this;
    }
    public String getHuaweiChannelImportance() {
        return this.huaweiChannelImportance;
    }

    public ChannelProperties setHuaweiMessageUrgency(String huaweiMessageUrgency) {
        this.huaweiMessageUrgency = huaweiMessageUrgency;
        return this;
    }
    public String getHuaweiMessageUrgency() {
        return this.huaweiMessageUrgency;
    }

    public ChannelProperties setMainActivity(String mainActivity) {
        this.mainActivity = mainActivity;
        return this;
    }
    public String getMainActivity() {
        return this.mainActivity;
    }

    public ChannelProperties setOppoCategory(String oppoCategory) {
        this.oppoCategory = oppoCategory;
        return this;
    }
    public String getOppoCategory() {
        return this.oppoCategory;
    }

    public ChannelProperties setOppoChannelId(String oppoChannelId) {
        this.oppoChannelId = oppoChannelId;
        return this;
    }
    public String getOppoChannelId() {
        return this.oppoChannelId;
    }

    public ChannelProperties setOppoMsgTemplate(java.util.Map<String, ?> oppoMsgTemplate) {
        this.oppoMsgTemplate = oppoMsgTemplate;
        return this;
    }
    public java.util.Map<String, ?> getOppoMsgTemplate() {
        return this.oppoMsgTemplate;
    }

    public ChannelProperties setOppoNotifyLevel(String oppoNotifyLevel) {
        this.oppoNotifyLevel = oppoNotifyLevel;
        return this;
    }
    public String getOppoNotifyLevel() {
        return this.oppoNotifyLevel;
    }

    public ChannelProperties setUseHuaweiMessage(String useHuaweiMessage) {
        this.useHuaweiMessage = useHuaweiMessage;
        return this;
    }
    public String getUseHuaweiMessage() {
        return this.useHuaweiMessage;
    }

    public ChannelProperties setUseHuaweiPlainMessage(String useHuaweiPlainMessage) {
        this.useHuaweiPlainMessage = useHuaweiPlainMessage;
        return this;
    }
    public String getUseHuaweiPlainMessage() {
        return this.useHuaweiPlainMessage;
    }

    public ChannelProperties setVivoAddBadge(String vivoAddBadge) {
        this.vivoAddBadge = vivoAddBadge;
        return this;
    }
    public String getVivoAddBadge() {
        return this.vivoAddBadge;
    }

    public ChannelProperties setVivoCategory(String vivoCategory) {
        this.vivoCategory = vivoCategory;
        return this;
    }
    public String getVivoCategory() {
        return this.vivoCategory;
    }

    public ChannelProperties setVivoPushMode(String vivoPushMode) {
        this.vivoPushMode = vivoPushMode;
        return this;
    }
    public String getVivoPushMode() {
        return this.vivoPushMode;
    }

    public ChannelProperties setVivoTemplateId(String vivoTemplateId) {
        this.vivoTemplateId = vivoTemplateId;
        return this;
    }
    public String getVivoTemplateId() {
        return this.vivoTemplateId;
    }

    public ChannelProperties setVivoTemplateParams(java.util.Map<String, ?> vivoTemplateParams) {
        this.vivoTemplateParams = vivoTemplateParams;
        return this;
    }
    public java.util.Map<String, ?> getVivoTemplateParams() {
        return this.vivoTemplateParams;
    }

    public ChannelProperties setXiaomiChannelId(String xiaomiChannelId) {
        this.xiaomiChannelId = xiaomiChannelId;
        return this;
    }
    public String getXiaomiChannelId() {
        return this.xiaomiChannelId;
    }

    public ChannelProperties setXiaomiExtraProperties(java.util.Map<String, ?> xiaomiExtraProperties) {
        this.xiaomiExtraProperties = xiaomiExtraProperties;
        return this;
    }
    public java.util.Map<String, ?> getXiaomiExtraProperties() {
        return this.xiaomiExtraProperties;
    }

}
