// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.push20261118.models;

import com.aliyun.tea.*;

public class PushTask extends TeaModel {
    /**
     * <p>推送任务的执行方式。取值：PUSH_IMMEDIATELY（立即推送）、SCHEDULED_PUSH（定时推送）、CREATE_CONTINUOUS_PUSH（创建持续推送任务）、CONTINUOUS_PUSH（持续推送追加目标）。</p>
     * 
     * <strong>example:</strong>
     * <p>PUSH_IMMEDIATELY</p>
     */
    @NameInMap("Action")
    public String action;

    /**
     * <p>应用内透传消息配置，送达终端后由客户端 SDK 回调应用逻辑，系统不自动弹出通知栏。</p>
     */
    @NameInMap("Message")
    public PushTaskMessage message;

    /**
     * <p>系统通知栏展示文案及 iOS、Android 各平台扩展参数。</p>
     */
    @NameInMap("Notification")
    public PushTaskNotification notification;

    /**
     * <p>推送通道范围、定时与过期时间及批次号配置。</p>
     */
    @NameInMap("Options")
    public PushTaskOptions options;

    /**
     * <p>推送目标设备或人群的筛选条件。</p>
     */
    @NameInMap("Target")
    public PushTaskTarget target;

    public static PushTask build(java.util.Map<String, ?> map) throws Exception {
        PushTask self = new PushTask();
        return TeaModel.build(map, self);
    }

    public PushTask setAction(String action) {
        this.action = action;
        return this;
    }
    public String getAction() {
        return this.action;
    }

    public PushTask setMessage(PushTaskMessage message) {
        this.message = message;
        return this;
    }
    public PushTaskMessage getMessage() {
        return this.message;
    }

    public PushTask setNotification(PushTaskNotification notification) {
        this.notification = notification;
        return this;
    }
    public PushTaskNotification getNotification() {
        return this.notification;
    }

    public PushTask setOptions(PushTaskOptions options) {
        this.options = options;
        return this;
    }
    public PushTaskOptions getOptions() {
        return this.options;
    }

    public PushTask setTarget(PushTaskTarget target) {
        this.target = target;
        return this;
    }
    public PushTaskTarget getTarget() {
        return this.target;
    }

    public static class PushTaskMessage extends TeaModel {
        /**
         * <p>应用内透传消息的正文或自定义业务 JSON 字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;orderId&quot;:&quot;202612010001&quot;}</p>
         */
        @NameInMap("Body")
        public String body;

        /**
         * <p>应用内透传消息的标题文本。</p>
         * 
         * <strong>example:</strong>
         * <p>订单状态变更</p>
         */
        @NameInMap("Title")
        public String title;

        public static PushTaskMessage build(java.util.Map<String, ?> map) throws Exception {
            PushTaskMessage self = new PushTaskMessage();
            return TeaModel.build(map, self);
        }

        public PushTaskMessage setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public PushTaskMessage setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class PushTaskNotificationAndroidOptionsAccs extends TeaModel {
        /**
         * <p>客户端 SDK 本地注册的自定义通知栏布局编号。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("CustomStyle")
        public Integer customStyle;

        /**
         * <p>通知到达时的设备提醒方式：VIBRATE（震动）、SOUND（铃声）、BOTH（震动加铃声）、NONE（静音）。</p>
         * 
         * <strong>example:</strong>
         * <p>BOTH</p>
         */
        @NameInMap("NotifyType")
        public String notifyType;

        /**
         * <p>当 OpenType 为 ACTIVITY 时拉起的客户端完整 Activity 类名。</p>
         * 
         * <strong>example:</strong>
         * <p>com.example.app.DetailActivity</p>
         */
        @NameInMap("OpenActivity")
        public String openActivity;

        /**
         * <p>点击通知后的打开方式：APPLICATION（打开应用）、ACTIVITY（打开页面）、URL（打开链接）、NONE（无动作）。</p>
         * 
         * <strong>example:</strong>
         * <p>APPLICATION</p>
         */
        @NameInMap("OpenType")
        public String openType;

        /**
         * <p>当 OpenType 为 URL 时跳转的 HTTP 或 HTTPS 网页地址。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/detail">https://example.com/detail</a></p>
         */
        @NameInMap("OpenUrl")
        public String openUrl;

        /**
         * <p>Android 通知优先级，取值范围 -2 至 2。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Priority")
        public Integer priority;

        /**
         * <p>客户端通知按会话聚合分组的标识。</p>
         * 
         * <strong>example:</strong>
         * <p>thread_1001</p>
         */
        @NameInMap("ThreadId")
        public String threadId;

        public static PushTaskNotificationAndroidOptionsAccs build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroidOptionsAccs self = new PushTaskNotificationAndroidOptionsAccs();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroidOptionsAccs setCustomStyle(Integer customStyle) {
            this.customStyle = customStyle;
            return this;
        }
        public Integer getCustomStyle() {
            return this.customStyle;
        }

        public PushTaskNotificationAndroidOptionsAccs setNotifyType(String notifyType) {
            this.notifyType = notifyType;
            return this;
        }
        public String getNotifyType() {
            return this.notifyType;
        }

        public PushTaskNotificationAndroidOptionsAccs setOpenActivity(String openActivity) {
            this.openActivity = openActivity;
            return this;
        }
        public String getOpenActivity() {
            return this.openActivity;
        }

        public PushTaskNotificationAndroidOptionsAccs setOpenType(String openType) {
            this.openType = openType;
            return this;
        }
        public String getOpenType() {
            return this.openType;
        }

        public PushTaskNotificationAndroidOptionsAccs setOpenUrl(String openUrl) {
            this.openUrl = openUrl;
            return this;
        }
        public String getOpenUrl() {
            return this.openUrl;
        }

        public PushTaskNotificationAndroidOptionsAccs setPriority(Integer priority) {
            this.priority = priority;
            return this;
        }
        public Integer getPriority() {
            return this.priority;
        }

        public PushTaskNotificationAndroidOptionsAccs setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

    }

    public static class PushTaskNotificationAndroidOptionsHonor extends TeaModel {
        /**
         * <p>荣耀通知重要度分类：0（资讯营销类）、1（服务与通讯类）。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Importance")
        public Integer importance;

        public static PushTaskNotificationAndroidOptionsHonor build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroidOptionsHonor self = new PushTaskNotificationAndroidOptionsHonor();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroidOptionsHonor setImportance(Integer importance) {
            this.importance = importance;
            return this;
        }
        public Integer getImportance() {
            return this.importance;
        }

    }

    public static class PushTaskNotificationAndroidOptionsHuawei extends TeaModel {
        /**
         * <p>华为通知业务形态：0（普通通知消息）、1（实况窗消息）。</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("BusinessType")
        public Integer businessType;

        /**
         * <p>华为推送特殊权益消息自分类标识，如 IM、VOIP、TRAVEL 等。</p>
         * 
         * <strong>example:</strong>
         * <p>IM</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>华为消息分类级别：0（资讯营销类）、1（服务与通讯类）。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Importance")
        public Integer importance;

        /**
         * <p>华为实况窗通知原始 JSON 字符串负载。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;event&quot;:&quot;DELIVERY&quot;,&quot;status&quot;:1}</p>
         */
        @NameInMap("LiveNotificationPayload")
        public String liveNotificationPayload;

        /**
         * <p>华为推送控制台配置的下行消息回执项目 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>hw_receipt_01</p>
         */
        @NameInMap("ReceiptId")
        public String receiptId;

        /**
         * <p>华为通道投递紧急度级别，支持 HIGH 与 NORMAL。</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("Urgency")
        public String urgency;

        public static PushTaskNotificationAndroidOptionsHuawei build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroidOptionsHuawei self = new PushTaskNotificationAndroidOptionsHuawei();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroidOptionsHuawei setBusinessType(Integer businessType) {
            this.businessType = businessType;
            return this;
        }
        public Integer getBusinessType() {
            return this.businessType;
        }

        public PushTaskNotificationAndroidOptionsHuawei setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public PushTaskNotificationAndroidOptionsHuawei setImportance(Integer importance) {
            this.importance = importance;
            return this;
        }
        public Integer getImportance() {
            return this.importance;
        }

        public PushTaskNotificationAndroidOptionsHuawei setLiveNotificationPayload(String liveNotificationPayload) {
            this.liveNotificationPayload = liveNotificationPayload;
            return this;
        }
        public String getLiveNotificationPayload() {
            return this.liveNotificationPayload;
        }

        public PushTaskNotificationAndroidOptionsHuawei setReceiptId(String receiptId) {
            this.receiptId = receiptId;
            return this;
        }
        public String getReceiptId() {
            return this.receiptId;
        }

        public PushTaskNotificationAndroidOptionsHuawei setUrgency(String urgency) {
            this.urgency = urgency;
            return this;
        }
        public String getUrgency() {
            return this.urgency;
        }

    }

    public static class PushTaskNotificationAndroidOptionsOppo extends TeaModel {
        /**
         * <p>OPPO 通道消息分类标识，如 IM、ACCOUNT、ORDER、CONTENT 等。</p>
         * 
         * <strong>example:</strong>
         * <p>IM</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>移除或结束 OPPO 流体云卡片展示的数据 JSON 字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;orderId&quot;:&quot;202612010001&quot;}</p>
         */
        @NameInMap("DeleteIntentData")
        public String deleteIntentData;

        /**
         * <p>OPPO 流体云智能服务意图配置 JSON 字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;intent&quot;:&quot;ORDER_STATUS&quot;}</p>
         */
        @NameInMap("IntelligentIntent")
        public String intelligentIntent;

        /**
         * <p>OPPO 通知提醒方式等级：1（通知栏）、2（通知栏与锁屏）、16（横幅震动铃声强提醒）。</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("NotifyLevel")
        public Long notifyLevel;

        /**
         * <p>OPPO 私信模板正文变量替换 JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;contentVar&quot;:&quot;包裹已派送&quot;}</p>
         */
        @NameInMap("PrivateContentParameters")
        public String privateContentParameters;

        /**
         * <p>OPPO 开放平台申请通过的私信模板 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>oppo_tpl_1001</p>
         */
        @NameInMap("PrivateMsgTemplateId")
        public String privateMsgTemplateId;

        /**
         * <p>OPPO 私信模板标题变量替换 JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;titleVar&quot;:&quot;提醒&quot;}</p>
         */
        @NameInMap("PrivateTitleParameters")
        public String privateTitleParameters;

        public static PushTaskNotificationAndroidOptionsOppo build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroidOptionsOppo self = new PushTaskNotificationAndroidOptionsOppo();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroidOptionsOppo setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public PushTaskNotificationAndroidOptionsOppo setDeleteIntentData(String deleteIntentData) {
            this.deleteIntentData = deleteIntentData;
            return this;
        }
        public String getDeleteIntentData() {
            return this.deleteIntentData;
        }

        public PushTaskNotificationAndroidOptionsOppo setIntelligentIntent(String intelligentIntent) {
            this.intelligentIntent = intelligentIntent;
            return this;
        }
        public String getIntelligentIntent() {
            return this.intelligentIntent;
        }

        public PushTaskNotificationAndroidOptionsOppo setNotifyLevel(Long notifyLevel) {
            this.notifyLevel = notifyLevel;
            return this;
        }
        public Long getNotifyLevel() {
            return this.notifyLevel;
        }

        public PushTaskNotificationAndroidOptionsOppo setPrivateContentParameters(String privateContentParameters) {
            this.privateContentParameters = privateContentParameters;
            return this;
        }
        public String getPrivateContentParameters() {
            return this.privateContentParameters;
        }

        public PushTaskNotificationAndroidOptionsOppo setPrivateMsgTemplateId(String privateMsgTemplateId) {
            this.privateMsgTemplateId = privateMsgTemplateId;
            return this;
        }
        public String getPrivateMsgTemplateId() {
            return this.privateMsgTemplateId;
        }

        public PushTaskNotificationAndroidOptionsOppo setPrivateTitleParameters(String privateTitleParameters) {
            this.privateTitleParameters = privateTitleParameters;
            return this;
        }
        public String getPrivateTitleParameters() {
            return this.privateTitleParameters;
        }

    }

    public static class PushTaskNotificationAndroidOptions extends TeaModel {
        /**
         * <p>Android 自有长连通道在线下发通知时的点击行为与提醒参数。</p>
         */
        @NameInMap("Accs")
        public PushTaskNotificationAndroidOptionsAccs accs;

        /**
         * <p>荣耀 Push 厂商通道专属分类配置。</p>
         */
        @NameInMap("Honor")
        public PushTaskNotificationAndroidOptionsHonor honor;

        /**
         * <p>华为 HMS Push 厂商通道专属分类、回执与实况窗配置。</p>
         */
        @NameInMap("Huawei")
        public PushTaskNotificationAndroidOptionsHuawei huawei;

        /**
         * <p>OPPO Push 厂商通道专属分类、私信模板与流体云配置。</p>
         */
        @NameInMap("Oppo")
        public PushTaskNotificationAndroidOptionsOppo oppo;

        public static PushTaskNotificationAndroidOptions build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroidOptions self = new PushTaskNotificationAndroidOptions();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroidOptions setAccs(PushTaskNotificationAndroidOptionsAccs accs) {
            this.accs = accs;
            return this;
        }
        public PushTaskNotificationAndroidOptionsAccs getAccs() {
            return this.accs;
        }

        public PushTaskNotificationAndroidOptions setHonor(PushTaskNotificationAndroidOptionsHonor honor) {
            this.honor = honor;
            return this;
        }
        public PushTaskNotificationAndroidOptionsHonor getHonor() {
            return this.honor;
        }

        public PushTaskNotificationAndroidOptions setHuawei(PushTaskNotificationAndroidOptionsHuawei huawei) {
            this.huawei = huawei;
            return this;
        }
        public PushTaskNotificationAndroidOptionsHuawei getHuawei() {
            return this.huawei;
        }

        public PushTaskNotificationAndroidOptions setOppo(PushTaskNotificationAndroidOptionsOppo oppo) {
            this.oppo = oppo;
            return this;
        }
        public PushTaskNotificationAndroidOptionsOppo getOppo() {
            return this.oppo;
        }

    }

    public static class PushTaskNotificationAndroid extends TeaModel {
        /**
         * <p>华为等厂商桌面更新应用角标时关联的应用主入口 Activity 类名。</p>
         * 
         * <strong>example:</strong>
         * <p>com.example.app.MainActivity</p>
         */
        @NameInMap("BadgeActivity")
        public String badgeActivity;

        /**
         * <p>在 Android 桌面应用图标当前角标数基础上累加的数值。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BadgeAddNum")
        public Integer badgeAddNum;

        /**
         * <p>直接设置 Android 桌面应用图标角标显示的数字。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("BadgeSetNum")
        public Integer badgeSetNum;

        /**
         * <p>Android 8.0 及以上客户端注册的 NotificationChannel ID。</p>
         * 
         * <strong>example:</strong>
         * <p>default_channel</p>
         */
        @NameInMap("ChannelId")
        public String channelId;

        /**
         * <p>随通知传递给 Android 客户端的自定义键值 JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;page&quot;:&quot;detail&quot;,&quot;id&quot;:&quot;1001&quot;}</p>
         */
        @NameInMap("ExtParameters")
        public String extParameters;

        /**
         * <p>Android 通知栏归组展示的分组标识。</p>
         * 
         * <strong>example:</strong>
         * <p>group_order</p>
         */
        @NameInMap("GroupId")
        public String groupId;

        /**
         * <p>Android 通知栏右侧大图标（LargeIcon）的 HTTPS 地址。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/thumb.png">https://example.com/thumb.png</a></p>
         */
        @NameInMap("ImageUrl")
        public String imageUrl;

        /**
         * <p>当 RenderStyle 为 MULTI_LINE 时通知栏逐行展示的文本列表。</p>
         */
        @NameInMap("InboxContent")
        public java.util.List<String> inboxContent;

        /**
         * <p>Android 客户端 res/raw 目录下预置的自定义提示音资源名。</p>
         * 
         * <strong>example:</strong>
         * <p>notify_sound</p>
         */
        @NameInMap("Music")
        public String music;

        /**
         * <p>Android 客户端通知栏消息 ID，相同 ID 的新通知会覆盖旧通知。</p>
         * 
         * <strong>example:</strong>
         * <p>1001</p>
         */
        @NameInMap("NotifyId")
        public Integer notifyId;

        /**
         * <p>针对自有长连（Accs）及各 Android 厂商通道的高级差异化参数。</p>
         */
        @NameInMap("Options")
        public PushTaskNotificationAndroidOptions options;

        /**
         * <p>当 RenderStyle 为 BIG_PICTURE 时展示的大图 HTTPS 地址。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/banner.jpg">https://example.com/banner.jpg</a></p>
         */
        @NameInMap("PictureUrl")
        public String pictureUrl;

        /**
         * <p>Android 通知栏渲染样式，支持 NORMAL、BIG_TEXT、BIG_PICTURE、MULTI_LINE。</p>
         * 
         * <strong>example:</strong>
         * <p>NORMAL</p>
         */
        @NameInMap("RenderStyle")
        public String renderStyle;

        /**
         * <p>是否将该通知标记为厂商通道测试消息。</p>
         */
        @NameInMap("TestMessage")
        public Boolean testMessage;

        /**
         * <p>Android 离线厂商通道点击通知时唤起的客户端 Activity 完整类名。</p>
         * 
         * <strong>example:</strong>
         * <p>com.example.app.PopupPushActivity</p>
         */
        @NameInMap("VendorChannelActivity")
        public String vendorChannelActivity;

        public static PushTaskNotificationAndroid build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationAndroid self = new PushTaskNotificationAndroid();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationAndroid setBadgeActivity(String badgeActivity) {
            this.badgeActivity = badgeActivity;
            return this;
        }
        public String getBadgeActivity() {
            return this.badgeActivity;
        }

        public PushTaskNotificationAndroid setBadgeAddNum(Integer badgeAddNum) {
            this.badgeAddNum = badgeAddNum;
            return this;
        }
        public Integer getBadgeAddNum() {
            return this.badgeAddNum;
        }

        public PushTaskNotificationAndroid setBadgeSetNum(Integer badgeSetNum) {
            this.badgeSetNum = badgeSetNum;
            return this;
        }
        public Integer getBadgeSetNum() {
            return this.badgeSetNum;
        }

        public PushTaskNotificationAndroid setChannelId(String channelId) {
            this.channelId = channelId;
            return this;
        }
        public String getChannelId() {
            return this.channelId;
        }

        public PushTaskNotificationAndroid setExtParameters(String extParameters) {
            this.extParameters = extParameters;
            return this;
        }
        public String getExtParameters() {
            return this.extParameters;
        }

        public PushTaskNotificationAndroid setGroupId(String groupId) {
            this.groupId = groupId;
            return this;
        }
        public String getGroupId() {
            return this.groupId;
        }

        public PushTaskNotificationAndroid setImageUrl(String imageUrl) {
            this.imageUrl = imageUrl;
            return this;
        }
        public String getImageUrl() {
            return this.imageUrl;
        }

        public PushTaskNotificationAndroid setInboxContent(java.util.List<String> inboxContent) {
            this.inboxContent = inboxContent;
            return this;
        }
        public java.util.List<String> getInboxContent() {
            return this.inboxContent;
        }

        public PushTaskNotificationAndroid setMusic(String music) {
            this.music = music;
            return this;
        }
        public String getMusic() {
            return this.music;
        }

        public PushTaskNotificationAndroid setNotifyId(Integer notifyId) {
            this.notifyId = notifyId;
            return this;
        }
        public Integer getNotifyId() {
            return this.notifyId;
        }

        public PushTaskNotificationAndroid setOptions(PushTaskNotificationAndroidOptions options) {
            this.options = options;
            return this;
        }
        public PushTaskNotificationAndroidOptions getOptions() {
            return this.options;
        }

        public PushTaskNotificationAndroid setPictureUrl(String pictureUrl) {
            this.pictureUrl = pictureUrl;
            return this;
        }
        public String getPictureUrl() {
            return this.pictureUrl;
        }

        public PushTaskNotificationAndroid setRenderStyle(String renderStyle) {
            this.renderStyle = renderStyle;
            return this;
        }
        public String getRenderStyle() {
            return this.renderStyle;
        }

        public PushTaskNotificationAndroid setTestMessage(Boolean testMessage) {
            this.testMessage = testMessage;
            return this;
        }
        public Boolean getTestMessage() {
            return this.testMessage;
        }

        public PushTaskNotificationAndroid setVendorChannelActivity(String vendorChannelActivity) {
            this.vendorChannelActivity = vendorChannelActivity;
            return this;
        }
        public String getVendorChannelActivity() {
            return this.vendorChannelActivity;
        }

    }

    public static class PushTaskNotificationIosLiveActivity extends TeaModel {
        /**
         * <p>创建实时活动（start）时传入的静态属性 JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;merchantName&quot;:&quot;EMAS Store&quot;}</p>
         */
        @NameInMap("Attributes")
        public String attributes;

        /**
         * <p>客户端定义的 ActivityAttributes 结构体名称，创建实时活动（start）时使用。</p>
         * 
         * <strong>example:</strong>
         * <p>OrderDeliveryAttributes</p>
         */
        @NameInMap("AttributesType")
        public String attributesType;

        /**
         * <p>更新或结束实时活动时的动态状态（content-state）JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;status&quot;:&quot;DELIVERING&quot;,&quot;etaMinutes&quot;:15}</p>
         */
        @NameInMap("ContentState")
        public String contentState;

        /**
         * <p>结束实时活动后从锁屏界面自动移除的 Unix 秒级时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1796198400</p>
         */
        @NameInMap("DismissalDate")
        public Long dismissalDate;

        /**
         * <p>实时活动生命周期事件类型，支持 start（创建）、update（更新）、end（结束）。</p>
         * 
         * <strong>example:</strong>
         * <p>update</p>
         */
        @NameInMap("Event")
        public String event;

        /**
         * <p>标识单个实时活动实例的业务唯一 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>la_order_1001</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>标记当前实时活动状态已陈旧的 Unix 秒级时间戳。</p>
         * 
         * <strong>example:</strong>
         * <p>1796194800</p>
         */
        @NameInMap("StaleDate")
        public Long staleDate;

        public static PushTaskNotificationIosLiveActivity build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationIosLiveActivity self = new PushTaskNotificationIosLiveActivity();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationIosLiveActivity setAttributes(String attributes) {
            this.attributes = attributes;
            return this;
        }
        public String getAttributes() {
            return this.attributes;
        }

        public PushTaskNotificationIosLiveActivity setAttributesType(String attributesType) {
            this.attributesType = attributesType;
            return this;
        }
        public String getAttributesType() {
            return this.attributesType;
        }

        public PushTaskNotificationIosLiveActivity setContentState(String contentState) {
            this.contentState = contentState;
            return this;
        }
        public String getContentState() {
            return this.contentState;
        }

        public PushTaskNotificationIosLiveActivity setDismissalDate(Long dismissalDate) {
            this.dismissalDate = dismissalDate;
            return this;
        }
        public Long getDismissalDate() {
            return this.dismissalDate;
        }

        public PushTaskNotificationIosLiveActivity setEvent(String event) {
            this.event = event;
            return this;
        }
        public String getEvent() {
            return this.event;
        }

        public PushTaskNotificationIosLiveActivity setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public PushTaskNotificationIosLiveActivity setStaleDate(Long staleDate) {
            this.staleDate = staleDate;
            return this;
        }
        public Long getStaleDate() {
            return this.staleDate;
        }

    }

    public static class PushTaskNotificationIos extends TeaModel {
        /**
         * <p>iOS 推送目标环境，支持 PRODUCT（生产环境）与 DEV（沙箱开发环境）。</p>
         * 
         * <strong>example:</strong>
         * <p>PRODUCT</p>
         */
        @NameInMap("ApnsEnv")
        public String apnsEnv;

        /**
         * <p>设置 iOS 应用图标右上角显示的固定角标数值，0 表示清除角标。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Badge")
        public Integer badge;

        /**
         * <p>是否由服务端自动对该设备的角标计数加 1。</p>
         */
        @NameInMap("BadgeAutoIncrement")
        public Boolean badgeAutoIncrement;

        /**
         * <p>关联客户端注册的 UNNotificationCategory 标识，用于展示快捷交互按钮。</p>
         * 
         * <strong>example:</strong>
         * <p>ORDER_CATEGORY</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>对应 APNs apns-collapse-id 请求头，相同标识的新通知会替换通知栏中的旧通知。</p>
         * 
         * <strong>example:</strong>
         * <p>collapse_order_1001</p>
         */
        @NameInMap("CollapseId")
        public String collapseId;

        /**
         * <p>随 APNs 载荷下发给客户端的自定义键值对，格式为 JSON 对象字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;route&quot;:&quot;/order/1001&quot;}</p>
         */
        @NameInMap("ExtParameters")
        public String extParameters;

        /**
         * <p>iOS 15 及以上通知中断级别，支持 passive、active、time-sensitive、critical。</p>
         * 
         * <strong>example:</strong>
         * <p>active</p>
         */
        @NameInMap("InterruptionLevel")
        public String interruptionLevel;

        /**
         * <p>iOS 锁屏与灵动岛实时活动（Live Activity）推送配置。</p>
         */
        @NameInMap("LiveActivity")
        public PushTaskNotificationIosLiveActivity liveActivity;

        /**
         * <p>iOS 通知到达时播放的提示音文件名，默认系统提示音填 default。</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("Music")
        public String music;

        /**
         * <p>是否开启 Notification Service Extension（mutable-content=1）以支持客户端富媒体处理。</p>
         */
        @NameInMap("Mutable")
        public Boolean mutable;

        /**
         * <p>iOS 15 及以上通知摘要排序权重评分，取值范围 0.0 至 1.0。</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("RelevanceScore")
        public Double relevanceScore;

        /**
         * <p>是否发送 APNs 静默后台通知（content-available=1）。</p>
         */
        @NameInMap("Silent")
        public Boolean silent;

        /**
         * <p>iOS 通知栏标题下方展示的副标题文本。</p>
         * 
         * <strong>example:</strong>
         * <p>物流动态</p>
         */
        @NameInMap("Subtitle")
        public String subtitle;

        /**
         * <p>iOS 通知中心按会话聚合分组展示的 thread-id。</p>
         * 
         * <strong>example:</strong>
         * <p>thread_chat_1001</p>
         */
        @NameInMap("ThreadId")
        public String threadId;

        public static PushTaskNotificationIos build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotificationIos self = new PushTaskNotificationIos();
            return TeaModel.build(map, self);
        }

        public PushTaskNotificationIos setApnsEnv(String apnsEnv) {
            this.apnsEnv = apnsEnv;
            return this;
        }
        public String getApnsEnv() {
            return this.apnsEnv;
        }

        public PushTaskNotificationIos setBadge(Integer badge) {
            this.badge = badge;
            return this;
        }
        public Integer getBadge() {
            return this.badge;
        }

        public PushTaskNotificationIos setBadgeAutoIncrement(Boolean badgeAutoIncrement) {
            this.badgeAutoIncrement = badgeAutoIncrement;
            return this;
        }
        public Boolean getBadgeAutoIncrement() {
            return this.badgeAutoIncrement;
        }

        public PushTaskNotificationIos setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public PushTaskNotificationIos setCollapseId(String collapseId) {
            this.collapseId = collapseId;
            return this;
        }
        public String getCollapseId() {
            return this.collapseId;
        }

        public PushTaskNotificationIos setExtParameters(String extParameters) {
            this.extParameters = extParameters;
            return this;
        }
        public String getExtParameters() {
            return this.extParameters;
        }

        public PushTaskNotificationIos setInterruptionLevel(String interruptionLevel) {
            this.interruptionLevel = interruptionLevel;
            return this;
        }
        public String getInterruptionLevel() {
            return this.interruptionLevel;
        }

        public PushTaskNotificationIos setLiveActivity(PushTaskNotificationIosLiveActivity liveActivity) {
            this.liveActivity = liveActivity;
            return this;
        }
        public PushTaskNotificationIosLiveActivity getLiveActivity() {
            return this.liveActivity;
        }

        public PushTaskNotificationIos setMusic(String music) {
            this.music = music;
            return this;
        }
        public String getMusic() {
            return this.music;
        }

        public PushTaskNotificationIos setMutable(Boolean mutable) {
            this.mutable = mutable;
            return this;
        }
        public Boolean getMutable() {
            return this.mutable;
        }

        public PushTaskNotificationIos setRelevanceScore(Double relevanceScore) {
            this.relevanceScore = relevanceScore;
            return this;
        }
        public Double getRelevanceScore() {
            return this.relevanceScore;
        }

        public PushTaskNotificationIos setSilent(Boolean silent) {
            this.silent = silent;
            return this;
        }
        public Boolean getSilent() {
            return this.silent;
        }

        public PushTaskNotificationIos setSubtitle(String subtitle) {
            this.subtitle = subtitle;
            return this;
        }
        public String getSubtitle() {
            return this.subtitle;
        }

        public PushTaskNotificationIos setThreadId(String threadId) {
            this.threadId = threadId;
            return this;
        }
        public String getThreadId() {
            return this.threadId;
        }

    }

    public static class PushTaskNotification extends TeaModel {
        /**
         * <p>Android 平台通知栏展示样式、角标及各通道行为配置。</p>
         */
        @NameInMap("Android")
        public PushTaskNotificationAndroid android;

        /**
         * <p>客户端系统通知栏展示的正文内容。</p>
         * 
         * <strong>example:</strong>
         * <p>您有一条新的系统通知，请点击查看。</p>
         */
        @NameInMap("Body")
        public String body;

        /**
         * <p>iOS 平台（APNs）通知栏样式、角标、静默推送与实时活动配置。</p>
         */
        @NameInMap("Ios")
        public PushTaskNotificationIos ios;

        /**
         * <p>客户端系统通知栏展示的主标题。</p>
         * 
         * <strong>example:</strong>
         * <p>新消息提醒</p>
         */
        @NameInMap("Title")
        public String title;

        public static PushTaskNotification build(java.util.Map<String, ?> map) throws Exception {
            PushTaskNotification self = new PushTaskNotification();
            return TeaModel.build(map, self);
        }

        public PushTaskNotification setAndroid(PushTaskNotificationAndroid android) {
            this.android = android;
            return this;
        }
        public PushTaskNotificationAndroid getAndroid() {
            return this.android;
        }

        public PushTaskNotification setBody(String body) {
            this.body = body;
            return this;
        }
        public String getBody() {
            return this.body;
        }

        public PushTaskNotification setIos(PushTaskNotificationIos ios) {
            this.ios = ios;
            return this;
        }
        public PushTaskNotificationIos getIos() {
            return this.ios;
        }

        public PushTaskNotification setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

    public static class PushTaskOptions extends TeaModel {
        /**
         * <p>推送任务与离线缓存消息的绝对过期时间，支持 UTC ISO-8601 时间格式或毫秒时间戳字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-04T12:00:00Z</p>
         */
        @NameInMap("ExpireTime")
        public String expireTime;

        /**
         * <p>调用方自定义的业务任务批次追踪标识。</p>
         * 
         * <strong>example:</strong>
         * <p>promo_20261201_01</p>
         */
        @NameInMap("JobKey")
        public String jobKey;

        /**
         * <p>可选的自定义正整数消息标识，未指定时由服务端自动生成。</p>
         * 
         * <strong>example:</strong>
         * <p>500001</p>
         */
        @NameInMap("MessageId")
        public Long messageId;

        /**
         * <p>定时推送任务的计划触发时间，支持 UTC ISO-8601 时间格式或毫秒时间戳字符串。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T12:00:00Z</p>
         */
        @NameInMap("PushTime")
        public String pushTime;

        /**
         * <p>当通知内容超出厂商或 APNs 字节上限时是否自动截断正文。</p>
         */
        @NameInMap("Trim")
        public Boolean trim;

        /**
         * <p>限定允许使用的推送通道，多个通道以英文逗号分隔，如 FCM,HUAWEI,APNS,LINK。</p>
         * 
         * <strong>example:</strong>
         * <p>FCM,HUAWEI,LINK</p>
         */
        @NameInMap("UseChannels")
        public String useChannels;

        public static PushTaskOptions build(java.util.Map<String, ?> map) throws Exception {
            PushTaskOptions self = new PushTaskOptions();
            return TeaModel.build(map, self);
        }

        public PushTaskOptions setExpireTime(String expireTime) {
            this.expireTime = expireTime;
            return this;
        }
        public String getExpireTime() {
            return this.expireTime;
        }

        public PushTaskOptions setJobKey(String jobKey) {
            this.jobKey = jobKey;
            return this;
        }
        public String getJobKey() {
            return this.jobKey;
        }

        public PushTaskOptions setMessageId(Long messageId) {
            this.messageId = messageId;
            return this;
        }
        public Long getMessageId() {
            return this.messageId;
        }

        public PushTaskOptions setPushTime(String pushTime) {
            this.pushTime = pushTime;
            return this;
        }
        public String getPushTime() {
            return this.pushTime;
        }

        public PushTaskOptions setTrim(Boolean trim) {
            this.trim = trim;
            return this;
        }
        public Boolean getTrim() {
            return this.trim;
        }

        public PushTaskOptions setUseChannels(String useChannels) {
            this.useChannels = useChannels;
            return this;
        }
        public String getUseChannels() {
            return this.useChannels;
        }

    }

    public static class PushTaskTarget extends TeaModel {
        /**
         * <p>目标设备的操作系统平台，支持 ANDROID、IOS、ALL。</p>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("Platform")
        public String platform;

        /**
         * <p>目标维度类型，支持 DEVICE（按设备）、ACCOUNT（按账号）、TAG（按标签）、ALL（全量设备）、FILE（按上传文件，当前支持 DEVICE,<fileKey>）等。</p>
         * 
         * <strong>example:</strong>
         * <p>DEVICE</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>目标匹配值。DEVICE 或 ACCOUNT 时为英文逗号分隔标识列表；TAG 时为标签条件；FILE 时为 DEVICE,<fileKey>；ALL 时可留空。</p>
         * 
         * <strong>example:</strong>
         * <p>e2b19f0842094578a123456789abcdef</p>
         */
        @NameInMap("Value")
        public String value;

        public static PushTaskTarget build(java.util.Map<String, ?> map) throws Exception {
            PushTaskTarget self = new PushTaskTarget();
            return TeaModel.build(map, self);
        }

        public PushTaskTarget setPlatform(String platform) {
            this.platform = platform;
            return this;
        }
        public String getPlatform() {
            return this.platform;
        }

        public PushTaskTarget setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public PushTaskTarget setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}
