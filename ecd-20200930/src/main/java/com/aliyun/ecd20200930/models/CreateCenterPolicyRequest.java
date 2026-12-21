// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateCenterPolicyRequest extends TeaModel {
    /**
     * <p>Specifies whether to enable the academic proxy feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AcademicProxy")
    public String academicProxy;

    /**
     * <p>Specifies whether the user has administrator permissions after logging on to the cloud computer.</p>
     * <blockquote>
     * <p>This feature is in targeted beta testing and is not publicly available.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>deny</p>
     */
    @NameInMap("AdminAccess")
    public String adminAccess;

    /**
     * <p>Specifies whether to enable administrator keyboard control in full-screen mode. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AdminKeyboardOnFullScreen")
    public String adminKeyboardOnFullScreen;

    /**
     * <p>Specifies whether to enable administrator keyboard control in Windows. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AdminKeyboardOnWindows")
    public String adminKeyboardOnWindows;

    /**
     * <p>Specifies whether to enable the screen capture prevention feature.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AppContentProtection")
    public String appContentProtection;

    /**
     * <p>The list of custom OSS buckets for mobile screenshots in the screen capture prevention feature.</p>
     */
    @NameInMap("AppScreenshotBuckets")
    public java.util.List<CreateCenterPolicyRequestAppScreenshotBuckets> appScreenshotBuckets;

    /**
     * <p>The color of the mobile screenshot reminder prompt text in hexadecimal format.</p>
     * 
     * <strong>example:</strong>
     * <p>#000000</p>
     */
    @NameInMap("AppScreenshotNoticeColor")
    public String appScreenshotNoticeColor;

    /**
     * <p>The English prompt text for mobile screenshot reminders.</p>
     * 
     * <strong>example:</strong>
     * <p>Screen recording and screenshots on the cloud desktop are prohibited. Your actions and content will be reported to the administrator and audited in real time.</p>
     */
    @NameInMap("AppScreenshotNoticeEn")
    public String appScreenshotNoticeEn;

    /**
     * <p>The Chinese prompt text for mobile screenshot reminders.</p>
     * 
     * <strong>example:</strong>
     * <p>Taking screenshots or recording the screen of a cloud desktop is prohibited. Your screenshot and screen recording activities, along with the captured content, are reported to the administrator in real time and logged for auditing. Violations will be penalized in accordance with company policies.</p>
     */
    @NameInMap("AppScreenshotNoticeZh")
    public String appScreenshotNoticeZh;

    /**
     * <p>The client IP address whitelist. After this parameter is configured, only IP addresses in the whitelisted CIDR blocks can access the cloud desktop.</p>
     */
    @NameInMap("AuthorizeAccessPolicyRule")
    public java.util.List<CreateCenterPolicyRequestAuthorizeAccessPolicyRule> authorizeAccessPolicyRule;

    /**
     * <p>The list of security group control rules.</p>
     */
    @NameInMap("AuthorizeSecurityPolicyRule")
    public java.util.List<CreateCenterPolicyRequestAuthorizeSecurityPolicyRule> authorizeSecurityPolicyRule;

    /**
     * <p>Specifies whether to enable automatic reconnection for the client.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("AutoReconnect")
    public String autoReconnect;

    /**
     * <p>Specifies whether to automatically save mobile screenshots. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("AutoSaveAppScreenshot")
    public String autoSaveAppScreenshot;

    /**
     * <p>The business channel. Valid values:</p>
     * <ul>
     * <li>Enterprise: Enterprise Edition.</li>
     * <li>Business: Business Edition.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Enterprise</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The business type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("BusinessType")
    public Integer businessType;

    /**
     * <p>The local camera redirection settings. This parameter takes effect when no local camera redirection policy is specified in DeviceRedirects.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("CameraRedirect")
    public String cameraRedirect;

    /**
     * <p>Specifies whether to display the client control menu. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("ClientControlMenu")
    public String clientControlMenu;

    /**
     * <p>Specifies whether to enable the custom snapshot creation feature on the client. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ClientCreateSnapshot")
    public String clientCreateSnapshot;

    /**
     * <p>The list of logon method control rules. This parameter is used to control which clients can be used to access the cloud desktop.</p>
     */
    @NameInMap("ClientType")
    public java.util.List<CreateCenterPolicyRequestClientType> clientType;

    /**
     * <p>The clipboard permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("Clipboard")
    public String clipboard;

    /**
     * <p>The fine-grained clipboard control configuration.</p>
     */
    @NameInMap("ClipboardGraineds")
    public java.util.List<CreateCenterPolicyRequestClipboardGraineds> clipboardGraineds;

    /**
     * <p>The clipboard scope.</p>
     * 
     * <strong>example:</strong>
     * <p>global</p>
     */
    @NameInMap("ClipboardScope")
    public String clipboardScope;

    /**
     * <p>Specifies whether color enhancement is enabled for design and 3D application common scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ColorEnhancement")
    public String colorEnhancement;

    /**
     * <p>Specifies whether to enable the local drive clipboard feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("CpdDriveClipboard")
    public String cpdDriveClipboard;

    /**
     * <p>The CPU throttling duration. Valid values: 30 to 120. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("CpuDownGradeDuration")
    public Integer cpuDownGradeDuration;

    /**
     * <p>Specifies whether to enable CPU load protection. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("CpuOverload")
    public String cpuOverload;

    /**
     * <p>The process name.</p>
     */
    @NameInMap("CpuProcessors")
    public java.util.List<String> cpuProcessors;

    /**
     * <p>Specifies whether the CPU protection mode is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("CpuProtectedMode")
    public String cpuProtectedMode;

    /**
     * <p>The overall CPU usage percentage. Valid values: 70 to 90.</p>
     * 
     * <strong>example:</strong>
     * <p>70</p>
     */
    @NameInMap("CpuRateLimit")
    public Integer cpuRateLimit;

    /**
     * <p>The overall CPU sampling duration. Valid values: 10 to 60. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("CpuSampleDuration")
    public Integer cpuSampleDuration;

    /**
     * <p>The single-core CPU usage percentage. Valid values: 70 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>70</p>
     */
    @NameInMap("CpuSingleRateLimit")
    public Integer cpuSingleRateLimit;

    /**
     * <p>The description of the NAS file system.</p>
     * 
     * <strong>example:</strong>
     * <p>newDescription</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The peripheral connection prompt setting.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("DeviceConnectHint")
    public String deviceConnectHint;

    /**
     * <p>The list of device redirection rules.</p>
     */
    @NameInMap("DeviceRedirects")
    public java.util.List<CreateCenterPolicyRequestDeviceRedirects> deviceRedirects;

    /**
     * <p>The list of custom peripheral rules.</p>
     */
    @NameInMap("DeviceRules")
    public java.util.List<CreateCenterPolicyRequestDeviceRules> deviceRules;

    /**
     * <p>Specifies whether to retain the session after disconnection.</p>
     * <blockquote>
     * <p>Applies only to cloud application policies.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>customTime</p>
     */
    @NameInMap("DisconnectKeepSession")
    public String disconnectKeepSession;

    /**
     * <p>The session retention duration after disconnection. Valid values: 30 to 7200. Unit: seconds.</p>
     * <blockquote>
     * <p>Applies only to cloud application policies.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("DisconnectKeepSessionTime")
    public Integer disconnectKeepSessionTime;

    /**
     * <p>Specifies whether to enable disk load protection. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("DiskOverload")
    public String diskOverload;

    /**
     * <p>The display mode.</p>
     * 
     * <strong>example:</strong>
     * <p>clientCustom</p>
     */
    @NameInMap("DisplayMode")
    public String displayMode;

    /**
     * <p>The domain name resolution policy.</p>
     */
    @NameInMap("DomainResolveRule")
    public java.util.List<CreateCenterPolicyRequestDomainResolveRule> domainResolveRule;

    /**
     * <p>The domain name resolution policy type.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("DomainResolveRuleType")
    public String domainResolveRuleType;

    /**
     * <p>Specifies whether to enable session bandwidth throttling.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("EnableSessionRateLimiting")
    public String enableSessionRateLimiting;

    /**
     * <p>Specifies whether users can request administrator assistance.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("EndUserApplyAdminCoordinate")
    public String endUserApplyAdminCoordinate;

    /**
     * <p>Specifies whether users in the same office network can share cloud computers.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("EndUserGroupCoordinate")
    public String endUserGroupCoordinate;

    /**
     * <p>Specifies whether to allow the use of external storage devices. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ExternalDrive")
    public String externalDrive;

    /**
     * <p>The file migration setting.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("FileMigrate")
    public String fileMigrate;

    /**
     * <p>The service address for the file transfer feature.</p>
     * 
     * <strong>example:</strong>
     * <p>filetransfer.example.com</p>
     */
    @NameInMap("FileTransferAddress")
    public String fileTransferAddress;

    /**
     * <p>The file size limit for a single transfer to the cloud desktop. This parameter must be used together with the transfer-in unit parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("FileTransferInSize")
    public Integer fileTransferInSize;

    /**
     * <p>The unit for the file size limit of a single transfer to the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>MB</p>
     */
    @NameInMap("FileTransferInUnit")
    public String fileTransferInUnit;

    /**
     * <p>The file size limit for a single transfer from the cloud desktop. This parameter must be used together with the transfer-out unit parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("FileTransferOutSize")
    public Integer fileTransferOutSize;

    /**
     * <p>The unit for the file size limit of a single transfer from the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>MB</p>
     */
    @NameInMap("FileTransferOutUnit")
    public String fileTransferOutUnit;

    /**
     * <p>Specifies whether to enable the file transfer size limit. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("FileTransferSizeLimit")
    public String fileTransferSizeLimit;

    /**
     * <p>The file transfer speed level.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("FileTransferSpeed")
    public String fileTransferSpeed;

    /**
     * <p>The effective location of the file transfer speed configured on the client.</p>
     * 
     * <strong>example:</strong>
     * <p>client</p>
     */
    @NameInMap("FileTransferSpeedLocation")
    public String fileTransferSpeedLocation;

    /**
     * <p>Specifies whether to enable file synchronization. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("FolderSync")
    public String folderSync;

    /**
     * <p>Specifies whether to enable the image quality policy for graphics-optimized cloud desktops. Enable this policy when high performance and user experience are required, such as in professional design scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("GpuAcceleration")
    public String gpuAcceleration;

    /**
     * <p>Specifies whether to enable configuration message prompts on the floating ball. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("HoverConfigMsg")
    public String hoverConfigMsg;

    /**
     * <p>The file transfer policy for the web client.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("Html5FileTransfer")
    public String html5FileTransfer;

    /**
     * <p>The network communication protocol.</p>
     * 
     * <strong>example:</strong>
     * <p>both</p>
     */
    @NameInMap("InternetCommunicationProtocol")
    public String internetCommunicationProtocol;

    /**
     * <p>Specifies whether to enable the network printer feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("InternetPrinter")
    public String internetPrinter;

    /**
     * <p>Specifies whether to enable keyboard control on the floating ball. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("KeyboardControl")
    public String keyboardControl;

    /**
     * <p>The local disk mapping permissions.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("LocalDrive")
    public String localDrive;

    /**
     * <p>The maximum retry time for reconnecting to a cloud desktop after a disconnection caused by objective reasons. Valid values: 30 to 7200. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("MaxReconnectTime")
    public Integer maxReconnectTime;

    /**
     * <p>Specifies whether to enable the MCP service. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("McpService")
    public String mcpService;

    /**
     * <p>The memory throttling duration for a single process. Valid values: 30 to 120. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("MemoryDownGradeDuration")
    public Integer memoryDownGradeDuration;

    /**
     * <p>Specifies whether to enable memory load protection. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MemoryOverload")
    public String memoryOverload;

    /**
     * <p>The process name.</p>
     */
    @NameInMap("MemoryProcessors")
    public java.util.List<String> memoryProcessors;

    /**
     * <p>Specifies whether the memory protection mode is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MemoryProtectedMode")
    public String memoryProtectedMode;

    /**
     * <p>The overall memory usage percentage. Valid values: 70 to 90.</p>
     * 
     * <strong>example:</strong>
     * <p>70</p>
     */
    @NameInMap("MemoryRateLimit")
    public Integer memoryRateLimit;

    /**
     * <p>The overall memory sampling duration. Valid values: 30 to 60. Unit: seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("MemorySampleDuration")
    public Integer memorySampleDuration;

    /**
     * <p>The memory usage percentage of a single process. Valid values: 30 to 60.</p>
     * 
     * <strong>example:</strong>
     * <p>40</p>
     */
    @NameInMap("MemorySingleRateLimit")
    public Integer memorySingleRateLimit;

    /**
     * <p>The MindCenter policy configuration.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;items&quot;:[&quot;English&quot;,1],&quot;enabled&quot;:true}</p>
     */
    @NameInMap("MindCenterConfig")
    public String mindCenterConfig;

    /**
     * <p>Specifies whether to provide a restart button in the floating ball of the cloud computer when you connect to the cloud computer from a mobile client (Android client&lt;props=&quot;china&quot;&gt; and iOS client).</p>
     * <blockquote>
     * <p>This parameter applies only to mobile clients of V7.4 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MobileRestart")
    public String mobileRestart;

    /**
     * <p>Specifies whether to enable Windows security controls on mobile devices.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MobileSafeMenu")
    public String mobileSafeMenu;

    /**
     * <p>Specifies whether to provide a shutdown button in the floating ball of the cloud computer when you connect from a mobile client (Android client&lt;props=&quot;china&quot;&gt; and iOS client).</p>
     * <blockquote>
     * <p>This parameter applies only to mobile clients of V7.4 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MobileShutdown")
    public String mobileShutdown;

    /**
     * <p>Specifies whether to enable Wuying Keeper on mobile devices.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MobileWuyingKeeper")
    public String mobileWuyingKeeper;

    /**
     * <p>Specifies whether to enable Wuying Assistant on mobile devices.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MobileWyAssistant")
    public String mobileWyAssistant;

    /**
     * <p>Specifies whether to enable the model library feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ModelLibrary")
    public String modelLibrary;

    /**
     * <p>Specifies whether to enable the multi-screen display feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("MultiScreen")
    public String multiScreen;

    /**
     * <p>The policy name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>testPolicyGroupName</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>Specifies whether to enable network redirection.</p>
     * <blockquote>
     * <p>This feature is in invitational preview and is not publicly available.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("NetRedirect")
    public String netRedirect;

    /**
     * <p>The details of the network redirection policy.</p>
     * <blockquote>
     * <p>This feature is in targeted invitation-only testing and is not publicly available.</p>
     * </blockquote>
     */
    @NameInMap("NetRedirectRule")
    public java.util.List<CreateCenterPolicyRequestNetRedirectRule> netRedirectRule;

    /**
     * <p>Specifies whether to disconnect the session upon inactivity.</p>
     * <blockquote>
     * <p>Applies only to cloud application policies.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("NoOperationDisconnect")
    public String noOperationDisconnect;

    /**
     * <p>The duration before disconnection due to inactivity. Valid values: 120 to 7200. Unit: seconds.</p>
     * <blockquote>
     * <p>Applies only to cloud application policies.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>120</p>
     */
    @NameInMap("NoOperationDisconnectTime")
    public Integer noOperationDisconnectTime;

    /**
     * <p>Specifies whether to enable the port proxy feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("PortProxy")
    public String portProxy;

    /**
     * <p>The printer pop-up prompt setting. Valid values:</p>
     * <ul>
     * <li>default: Default.</li>
     * <li>off: Disabled.</li>
     * <li>custom: Custom.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("PrinterAlert")
    public String printerAlert;

    /**
     * <p>The content of the printer pop-up prompt.</p>
     * 
     * <strong>example:</strong>
     * <p>Print Content</p>
     */
    @NameInMap("PrinterAlertContent")
    public String printerAlertContent;

    /**
     * <p>The title of the printer pop-up prompt.</p>
     * 
     * <strong>example:</strong>
     * <p>Print Title</p>
     */
    @NameInMap("PrinterAlertTitle")
    public String printerAlertTitle;

    /**
     * <p>The printer redirection policy. This parameter takes effect when no printer redirection policy is specified in DeviceRedirects.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("PrinterRedirect")
    public String printerRedirect;

    /**
     * <p>Specifies whether image quality enhancement is enabled for design and 3D application common scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("QualityEnhancement")
    public String qualityEnhancement;

    /**
     * <p>The screen recording duration after an event is detected in screen recording audit. Unit: minutes. Valid values: 10 to 60.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RecordEventDuration")
    public Integer recordEventDuration;

    /**
     * <p>The file name extensions for screen recording events.</p>
     */
    @NameInMap("RecordEventFileExts")
    public java.util.List<String> recordEventFileExts;

    /**
     * <p>The absolute paths for file monitoring in screen recording audit.</p>
     */
    @NameInMap("RecordEventFilePaths")
    public java.util.List<String> recordEventFilePaths;

    /**
     * <p>The levels of screen recording events.</p>
     */
    @NameInMap("RecordEventLevels")
    public java.util.List<CreateCenterPolicyRequestRecordEventLevels> recordEventLevels;

    /**
     * <p>The absolute paths for registry monitoring in screen recording audit.</p>
     */
    @NameInMap("RecordEventRegisters")
    public java.util.List<String> recordEventRegisters;

    /**
     * <p>The list of screen recording events.</p>
     */
    @NameInMap("RecordEvents")
    public java.util.List<String> recordEvents;

    /**
     * <p>Specifies whether to enable screen recording.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("Recording")
    public String recording;

    /**
     * <p>The option for recording the audio of the cloud computer.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("RecordingAudio")
    public String recordingAudio;

    /**
     * <p>The duration of each screen recording file. Unit: minutes. The recording file is automatically split and uploaded to the storage space based on the specified duration. When the file size reaches 300 MB, it is overwritten on a rolling basis. Valid values: 10 to 60.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("RecordingDuration")
    public Integer recordingDuration;

    /**
     * <p>The end time of screen recording. Format: HH:MM:SS. This value is valid only when the Recording parameter is set to PERIOD.</p>
     * 
     * <strong>example:</strong>
     * <p>08:59:00</p>
     */
    @NameInMap("RecordingEndTime")
    public String recordingEndTime;

    /**
     * <p>The retention period of screen recording files. Valid values: 1 to 180 days.</p>
     * 
     * <strong>example:</strong>
     * <p>15</p>
     */
    @NameInMap("RecordingExpires")
    public Integer recordingExpires;

    /**
     * <p>The frame rate of screen recording. Unit: FPS (frames per second).</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("RecordingFps")
    public String recordingFps;

    /**
     * <p>The start time of screen recording. Format: HH:MM:SS. This value is valid only when the Recording parameter is set to PERIOD.</p>
     * 
     * <strong>example:</strong>
     * <p>08:00:00</p>
     */
    @NameInMap("RecordingStartTime")
    public String recordingStartTime;

    /**
     * <p>Specifies whether to notify the end user that screen recording is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("RecordingUserNotify")
    public String recordingUserNotify;

    /**
     * <p>The notification message sent to the end user when screen recording is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>Screen recording is enabled</p>
     */
    @NameInMap("RecordingUserNotifyMessage")
    public String recordingUserNotifyMessage;

    /**
     * <p>The region ID. This feature is region-independent. Set this parameter to cn-shanghai.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The keyboard and mouse control permissions during remote assistance.</p>
     * 
     * <strong>example:</strong>
     * <p>fullControl</p>
     */
    @NameInMap("RemoteCoordinate")
    public String remoteCoordinate;

    /**
     * <p>Specifies whether to reset the cloud desktop.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ResetDesktop")
    public String resetDesktop;

    /**
     * <p>The DPI value of the screen resolution.</p>
     * 
     * <strong>example:</strong>
     * <p>96</p>
     */
    @NameInMap("ResolutionDpi")
    public Integer resolutionDpi;

    /**
     * <p>The height of the resolution. Unit: pixels. Valid values for cloud applications: 500 to 50000. Valid values for cloud computers: 480 to 4096.</p>
     * 
     * <strong>example:</strong>
     * <p>1280</p>
     */
    @NameInMap("ResolutionHeight")
    public Integer resolutionHeight;

    /**
     * <p>The resolution type.</p>
     * 
     * <strong>example:</strong>
     * <p>adaptive</p>
     */
    @NameInMap("ResolutionModel")
    public String resolutionModel;

    /**
     * <p>The width of the resolution. Unit: pixels. Valid values for cloud applications: 500 to 50000. Valid values for cloud computers: 640 to 4096.</p>
     * 
     * <strong>example:</strong>
     * <p>720</p>
     */
    @NameInMap("ResolutionWidth")
    public Integer resolutionWidth;

    /**
     * <p>The resource type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>desktop</p>
     */
    @NameInMap("ResourceType")
    public String resourceType;

    /**
     * <p>Specifies whether to enable the Security Center shortcut key. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("SafeMenu")
    public String safeMenu;

    /**
     * <p>The effective scope of the policy.</p>
     * 
     * <strong>example:</strong>
     * <p>GLOBAL</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>The value to be specified when <code>Scope</code> is set to <code>IP</code>. This parameter takes effect only when <code>Scope</code> is set to <code>IP</code>.</p>
     */
    @NameInMap("ScopeValue")
    public java.util.List<String> scopeValue;

    /**
     * <p>The screen display mode.</p>
     * 
     * <strong>example:</strong>
     * <p>auto</p>
     */
    @NameInMap("ScreenDisplayMode")
    public String screenDisplayMode;

    /**
     * <p>The maximum session bandwidth throttling. Unit: Kbps. Valid values: 2000 to 100000.</p>
     * 
     * <strong>example:</strong>
     * <p>2000</p>
     */
    @NameInMap("SessionMaxRateKbps")
    public Integer sessionMaxRateKbps;

    /**
     * <p>Specifies whether to enable smoothness enhancement for daily office scenarios.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("SmoothEnhancement")
    public String smoothEnhancement;

    /**
     * <p>Specifies whether to provide a status monitoring feature entry in the floating ball of the cloud computer.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("StatusMonitor")
    public String statusMonitor;

    /**
     * <p>The streaming mode for the scenario.</p>
     * 
     * <strong>example:</strong>
     * <p>smooth</p>
     */
    @NameInMap("StreamingMode")
    public String streamingMode;

    /**
     * <p>The target frame rate. Valid values: 10 to 60.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("TargetFps")
    public Integer targetFps;

    /**
     * <p>The application taskbar.</p>
     * <blockquote>
     * <p>This parameter applies only to cloud application policies.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("Taskbar")
    public String taskbar;

    /**
     * <p>Specifies whether to enable the triple-screen display feature. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("ThreeScreen")
    public String threeScreen;

    /**
     * <p>The USB redirection settings.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("UsbRedirect")
    public String usbRedirect;

    /**
     * <p>The USB redirection rule.</p>
     */
    @NameInMap("UsbSupplyRedirectRule")
    public java.util.List<CreateCenterPolicyRequestUsbSupplyRedirectRule> usbSupplyRedirectRule;

    /**
     * <p>Specifies whether to display the usage duration on the floating ball. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("UseTime")
    public String useTime;

    /**
     * <p>The average bitrate for video encoding. Unit: Kbps. Valid values: 1000 to 50000.</p>
     * 
     * <strong>example:</strong>
     * <p>2000</p>
     */
    @NameInMap("VideoEncAvgKbps")
    public Integer videoEncAvgKbps;

    /**
     * <p>The maximum QP for video encoding, which indicates the lowest image quality. Valid values: 0 to 51.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("VideoEncMaxQP")
    public Integer videoEncMaxQP;

    /**
     * <p>The minimum quantization parameter (QP) for video encoding, which indicates the highest quality. Valid values: 0 to 51.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("VideoEncMinQP")
    public Integer videoEncMinQP;

    /**
     * <p>The peak video encoding bitrate. Unit: Kbit/s. Valid values: 1000 to 50000.</p>
     * 
     * <strong>example:</strong>
     * <p>2000</p>
     */
    @NameInMap("VideoEncPeakKbps")
    public Integer videoEncPeakKbps;

    /**
     * <p>The video encoding policy.</p>
     * 
     * <strong>example:</strong>
     * <p>qualityFirst</p>
     */
    @NameInMap("VideoEncPolicy")
    public String videoEncPolicy;

    /**
     * <p>The multimedia redirection settings.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("VideoRedirect")
    public String videoRedirect;

    /**
     * <p>The image display quality policy.</p>
     * 
     * <strong>example:</strong>
     * <p>low</p>
     */
    @NameInMap("VisualQuality")
    public String visualQuality;

    /**
     * <p>The watermark settings.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("Watermark")
    public String watermark;

    /**
     * <p>The blind watermark anti-photography feature.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("WatermarkAntiCam")
    public String watermarkAntiCam;

    /**
     * <p>The font color of the watermark. Valid values: 0 to 16777215.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("WatermarkColor")
    public Integer watermarkColor;

    /**
     * <p>The number of watermark columns. Valid values: 3 to 10.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("WatermarkColumnAmount")
    public Integer watermarkColumnAmount;

    /**
     * <p>If you set the <code>WatermarkType</code> parameter to <code>custom</code>, you must use this parameter to specify the custom text.</p>
     * 
     * <strong>example:</strong>
     * <p>Internal data</p>
     */
    @NameInMap("WatermarkCustomText")
    public String watermarkCustomText;

    /**
     * <p>The tilt degree of the watermark. Valid values: -10 to -30.</p>
     * 
     * <strong>example:</strong>
     * <p>-10</p>
     */
    @NameInMap("WatermarkDegree")
    public Double watermarkDegree;

    /**
     * <p>The font size of the watermark. Valid values: 10 to 20.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("WatermarkFontSize")
    public Integer watermarkFontSize;

    /**
     * <p>The font style of the watermark.</p>
     * 
     * <strong>example:</strong>
     * <p>plain</p>
     */
    @NameInMap("WatermarkFontStyle")
    public String watermarkFontStyle;

    /**
     * <p>The blind watermark enhancement feature.</p>
     * 
     * <strong>example:</strong>
     * <p>medium</p>
     */
    @NameInMap("WatermarkPower")
    public String watermarkPower;

    /**
     * <p>The number of watermark rows. Valid values: 3 to 10.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("WatermarkRowAmount")
    public Integer watermarkRowAmount;

    /**
     * <p>The security priority rule for blind watermarks.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("WatermarkSecurity")
    public String watermarkSecurity;

    /**
     * <p>Specifies whether to enable the watermark shadow effect. Valid values:</p>
     * <ul>
     * <li>on: Enabled.</li>
     * <li>off: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("WatermarkShadow")
    public String watermarkShadow;

    /**
     * <p>The watermark opacity. A larger value indicates lower transparency. Valid values: 10 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("WatermarkTransparencyValue")
    public Integer watermarkTransparencyValue;

    /**
     * <p>The watermark type. You can select up to three types, separated by commas.</p>
     * <blockquote>
     * <p>If you set this parameter to <code>custom</code>, you must also use the <code>WatermarkCustomText</code> parameter to specify the custom text.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>EndUserId,HostName,ClientTime</p>
     */
    @NameInMap("WatermarkType")
    public String watermarkType;

    /**
     * <p>Specifies whether to enable Wuying Keeper.</p>
     * 
     * <strong>example:</strong>
     * <p>off</p>
     */
    @NameInMap("WuyingKeeper")
    public String wuyingKeeper;

    /**
     * <p>Specifies whether to provide the entry for the Wuying AI Assistant in the floating ball of the cloud desktop when you connect to the cloud desktop through a desktop client, including Windows and macOS clients.</p>
     * <blockquote>
     * <p>This parameter applies only to desktop clients of V7.7 or later.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("WyAssistant")
    public String wyAssistant;

    public static CreateCenterPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateCenterPolicyRequest self = new CreateCenterPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateCenterPolicyRequest setAcademicProxy(String academicProxy) {
        this.academicProxy = academicProxy;
        return this;
    }
    public String getAcademicProxy() {
        return this.academicProxy;
    }

    public CreateCenterPolicyRequest setAdminAccess(String adminAccess) {
        this.adminAccess = adminAccess;
        return this;
    }
    public String getAdminAccess() {
        return this.adminAccess;
    }

    public CreateCenterPolicyRequest setAdminKeyboardOnFullScreen(String adminKeyboardOnFullScreen) {
        this.adminKeyboardOnFullScreen = adminKeyboardOnFullScreen;
        return this;
    }
    public String getAdminKeyboardOnFullScreen() {
        return this.adminKeyboardOnFullScreen;
    }

    public CreateCenterPolicyRequest setAdminKeyboardOnWindows(String adminKeyboardOnWindows) {
        this.adminKeyboardOnWindows = adminKeyboardOnWindows;
        return this;
    }
    public String getAdminKeyboardOnWindows() {
        return this.adminKeyboardOnWindows;
    }

    public CreateCenterPolicyRequest setAppContentProtection(String appContentProtection) {
        this.appContentProtection = appContentProtection;
        return this;
    }
    public String getAppContentProtection() {
        return this.appContentProtection;
    }

    public CreateCenterPolicyRequest setAppScreenshotBuckets(java.util.List<CreateCenterPolicyRequestAppScreenshotBuckets> appScreenshotBuckets) {
        this.appScreenshotBuckets = appScreenshotBuckets;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestAppScreenshotBuckets> getAppScreenshotBuckets() {
        return this.appScreenshotBuckets;
    }

    public CreateCenterPolicyRequest setAppScreenshotNoticeColor(String appScreenshotNoticeColor) {
        this.appScreenshotNoticeColor = appScreenshotNoticeColor;
        return this;
    }
    public String getAppScreenshotNoticeColor() {
        return this.appScreenshotNoticeColor;
    }

    public CreateCenterPolicyRequest setAppScreenshotNoticeEn(String appScreenshotNoticeEn) {
        this.appScreenshotNoticeEn = appScreenshotNoticeEn;
        return this;
    }
    public String getAppScreenshotNoticeEn() {
        return this.appScreenshotNoticeEn;
    }

    public CreateCenterPolicyRequest setAppScreenshotNoticeZh(String appScreenshotNoticeZh) {
        this.appScreenshotNoticeZh = appScreenshotNoticeZh;
        return this;
    }
    public String getAppScreenshotNoticeZh() {
        return this.appScreenshotNoticeZh;
    }

    public CreateCenterPolicyRequest setAuthorizeAccessPolicyRule(java.util.List<CreateCenterPolicyRequestAuthorizeAccessPolicyRule> authorizeAccessPolicyRule) {
        this.authorizeAccessPolicyRule = authorizeAccessPolicyRule;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestAuthorizeAccessPolicyRule> getAuthorizeAccessPolicyRule() {
        return this.authorizeAccessPolicyRule;
    }

    public CreateCenterPolicyRequest setAuthorizeSecurityPolicyRule(java.util.List<CreateCenterPolicyRequestAuthorizeSecurityPolicyRule> authorizeSecurityPolicyRule) {
        this.authorizeSecurityPolicyRule = authorizeSecurityPolicyRule;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestAuthorizeSecurityPolicyRule> getAuthorizeSecurityPolicyRule() {
        return this.authorizeSecurityPolicyRule;
    }

    public CreateCenterPolicyRequest setAutoReconnect(String autoReconnect) {
        this.autoReconnect = autoReconnect;
        return this;
    }
    public String getAutoReconnect() {
        return this.autoReconnect;
    }

    public CreateCenterPolicyRequest setAutoSaveAppScreenshot(String autoSaveAppScreenshot) {
        this.autoSaveAppScreenshot = autoSaveAppScreenshot;
        return this;
    }
    public String getAutoSaveAppScreenshot() {
        return this.autoSaveAppScreenshot;
    }

    public CreateCenterPolicyRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public CreateCenterPolicyRequest setBusinessType(Integer businessType) {
        this.businessType = businessType;
        return this;
    }
    public Integer getBusinessType() {
        return this.businessType;
    }

    public CreateCenterPolicyRequest setCameraRedirect(String cameraRedirect) {
        this.cameraRedirect = cameraRedirect;
        return this;
    }
    public String getCameraRedirect() {
        return this.cameraRedirect;
    }

    public CreateCenterPolicyRequest setClientControlMenu(String clientControlMenu) {
        this.clientControlMenu = clientControlMenu;
        return this;
    }
    public String getClientControlMenu() {
        return this.clientControlMenu;
    }

    public CreateCenterPolicyRequest setClientCreateSnapshot(String clientCreateSnapshot) {
        this.clientCreateSnapshot = clientCreateSnapshot;
        return this;
    }
    public String getClientCreateSnapshot() {
        return this.clientCreateSnapshot;
    }

    public CreateCenterPolicyRequest setClientType(java.util.List<CreateCenterPolicyRequestClientType> clientType) {
        this.clientType = clientType;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestClientType> getClientType() {
        return this.clientType;
    }

    public CreateCenterPolicyRequest setClipboard(String clipboard) {
        this.clipboard = clipboard;
        return this;
    }
    public String getClipboard() {
        return this.clipboard;
    }

    public CreateCenterPolicyRequest setClipboardGraineds(java.util.List<CreateCenterPolicyRequestClipboardGraineds> clipboardGraineds) {
        this.clipboardGraineds = clipboardGraineds;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestClipboardGraineds> getClipboardGraineds() {
        return this.clipboardGraineds;
    }

    public CreateCenterPolicyRequest setClipboardScope(String clipboardScope) {
        this.clipboardScope = clipboardScope;
        return this;
    }
    public String getClipboardScope() {
        return this.clipboardScope;
    }

    public CreateCenterPolicyRequest setColorEnhancement(String colorEnhancement) {
        this.colorEnhancement = colorEnhancement;
        return this;
    }
    public String getColorEnhancement() {
        return this.colorEnhancement;
    }

    public CreateCenterPolicyRequest setCpdDriveClipboard(String cpdDriveClipboard) {
        this.cpdDriveClipboard = cpdDriveClipboard;
        return this;
    }
    public String getCpdDriveClipboard() {
        return this.cpdDriveClipboard;
    }

    public CreateCenterPolicyRequest setCpuDownGradeDuration(Integer cpuDownGradeDuration) {
        this.cpuDownGradeDuration = cpuDownGradeDuration;
        return this;
    }
    public Integer getCpuDownGradeDuration() {
        return this.cpuDownGradeDuration;
    }

    public CreateCenterPolicyRequest setCpuOverload(String cpuOverload) {
        this.cpuOverload = cpuOverload;
        return this;
    }
    public String getCpuOverload() {
        return this.cpuOverload;
    }

    public CreateCenterPolicyRequest setCpuProcessors(java.util.List<String> cpuProcessors) {
        this.cpuProcessors = cpuProcessors;
        return this;
    }
    public java.util.List<String> getCpuProcessors() {
        return this.cpuProcessors;
    }

    public CreateCenterPolicyRequest setCpuProtectedMode(String cpuProtectedMode) {
        this.cpuProtectedMode = cpuProtectedMode;
        return this;
    }
    public String getCpuProtectedMode() {
        return this.cpuProtectedMode;
    }

    public CreateCenterPolicyRequest setCpuRateLimit(Integer cpuRateLimit) {
        this.cpuRateLimit = cpuRateLimit;
        return this;
    }
    public Integer getCpuRateLimit() {
        return this.cpuRateLimit;
    }

    public CreateCenterPolicyRequest setCpuSampleDuration(Integer cpuSampleDuration) {
        this.cpuSampleDuration = cpuSampleDuration;
        return this;
    }
    public Integer getCpuSampleDuration() {
        return this.cpuSampleDuration;
    }

    public CreateCenterPolicyRequest setCpuSingleRateLimit(Integer cpuSingleRateLimit) {
        this.cpuSingleRateLimit = cpuSingleRateLimit;
        return this;
    }
    public Integer getCpuSingleRateLimit() {
        return this.cpuSingleRateLimit;
    }

    public CreateCenterPolicyRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateCenterPolicyRequest setDeviceConnectHint(String deviceConnectHint) {
        this.deviceConnectHint = deviceConnectHint;
        return this;
    }
    public String getDeviceConnectHint() {
        return this.deviceConnectHint;
    }

    public CreateCenterPolicyRequest setDeviceRedirects(java.util.List<CreateCenterPolicyRequestDeviceRedirects> deviceRedirects) {
        this.deviceRedirects = deviceRedirects;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestDeviceRedirects> getDeviceRedirects() {
        return this.deviceRedirects;
    }

    public CreateCenterPolicyRequest setDeviceRules(java.util.List<CreateCenterPolicyRequestDeviceRules> deviceRules) {
        this.deviceRules = deviceRules;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestDeviceRules> getDeviceRules() {
        return this.deviceRules;
    }

    public CreateCenterPolicyRequest setDisconnectKeepSession(String disconnectKeepSession) {
        this.disconnectKeepSession = disconnectKeepSession;
        return this;
    }
    public String getDisconnectKeepSession() {
        return this.disconnectKeepSession;
    }

    public CreateCenterPolicyRequest setDisconnectKeepSessionTime(Integer disconnectKeepSessionTime) {
        this.disconnectKeepSessionTime = disconnectKeepSessionTime;
        return this;
    }
    public Integer getDisconnectKeepSessionTime() {
        return this.disconnectKeepSessionTime;
    }

    public CreateCenterPolicyRequest setDiskOverload(String diskOverload) {
        this.diskOverload = diskOverload;
        return this;
    }
    public String getDiskOverload() {
        return this.diskOverload;
    }

    public CreateCenterPolicyRequest setDisplayMode(String displayMode) {
        this.displayMode = displayMode;
        return this;
    }
    public String getDisplayMode() {
        return this.displayMode;
    }

    public CreateCenterPolicyRequest setDomainResolveRule(java.util.List<CreateCenterPolicyRequestDomainResolveRule> domainResolveRule) {
        this.domainResolveRule = domainResolveRule;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestDomainResolveRule> getDomainResolveRule() {
        return this.domainResolveRule;
    }

    public CreateCenterPolicyRequest setDomainResolveRuleType(String domainResolveRuleType) {
        this.domainResolveRuleType = domainResolveRuleType;
        return this;
    }
    public String getDomainResolveRuleType() {
        return this.domainResolveRuleType;
    }

    public CreateCenterPolicyRequest setEnableSessionRateLimiting(String enableSessionRateLimiting) {
        this.enableSessionRateLimiting = enableSessionRateLimiting;
        return this;
    }
    public String getEnableSessionRateLimiting() {
        return this.enableSessionRateLimiting;
    }

    public CreateCenterPolicyRequest setEndUserApplyAdminCoordinate(String endUserApplyAdminCoordinate) {
        this.endUserApplyAdminCoordinate = endUserApplyAdminCoordinate;
        return this;
    }
    public String getEndUserApplyAdminCoordinate() {
        return this.endUserApplyAdminCoordinate;
    }

    public CreateCenterPolicyRequest setEndUserGroupCoordinate(String endUserGroupCoordinate) {
        this.endUserGroupCoordinate = endUserGroupCoordinate;
        return this;
    }
    public String getEndUserGroupCoordinate() {
        return this.endUserGroupCoordinate;
    }

    public CreateCenterPolicyRequest setExternalDrive(String externalDrive) {
        this.externalDrive = externalDrive;
        return this;
    }
    public String getExternalDrive() {
        return this.externalDrive;
    }

    public CreateCenterPolicyRequest setFileMigrate(String fileMigrate) {
        this.fileMigrate = fileMigrate;
        return this;
    }
    public String getFileMigrate() {
        return this.fileMigrate;
    }

    public CreateCenterPolicyRequest setFileTransferAddress(String fileTransferAddress) {
        this.fileTransferAddress = fileTransferAddress;
        return this;
    }
    public String getFileTransferAddress() {
        return this.fileTransferAddress;
    }

    public CreateCenterPolicyRequest setFileTransferInSize(Integer fileTransferInSize) {
        this.fileTransferInSize = fileTransferInSize;
        return this;
    }
    public Integer getFileTransferInSize() {
        return this.fileTransferInSize;
    }

    public CreateCenterPolicyRequest setFileTransferInUnit(String fileTransferInUnit) {
        this.fileTransferInUnit = fileTransferInUnit;
        return this;
    }
    public String getFileTransferInUnit() {
        return this.fileTransferInUnit;
    }

    public CreateCenterPolicyRequest setFileTransferOutSize(Integer fileTransferOutSize) {
        this.fileTransferOutSize = fileTransferOutSize;
        return this;
    }
    public Integer getFileTransferOutSize() {
        return this.fileTransferOutSize;
    }

    public CreateCenterPolicyRequest setFileTransferOutUnit(String fileTransferOutUnit) {
        this.fileTransferOutUnit = fileTransferOutUnit;
        return this;
    }
    public String getFileTransferOutUnit() {
        return this.fileTransferOutUnit;
    }

    public CreateCenterPolicyRequest setFileTransferSizeLimit(String fileTransferSizeLimit) {
        this.fileTransferSizeLimit = fileTransferSizeLimit;
        return this;
    }
    public String getFileTransferSizeLimit() {
        return this.fileTransferSizeLimit;
    }

    public CreateCenterPolicyRequest setFileTransferSpeed(String fileTransferSpeed) {
        this.fileTransferSpeed = fileTransferSpeed;
        return this;
    }
    public String getFileTransferSpeed() {
        return this.fileTransferSpeed;
    }

    public CreateCenterPolicyRequest setFileTransferSpeedLocation(String fileTransferSpeedLocation) {
        this.fileTransferSpeedLocation = fileTransferSpeedLocation;
        return this;
    }
    public String getFileTransferSpeedLocation() {
        return this.fileTransferSpeedLocation;
    }

    public CreateCenterPolicyRequest setFolderSync(String folderSync) {
        this.folderSync = folderSync;
        return this;
    }
    public String getFolderSync() {
        return this.folderSync;
    }

    public CreateCenterPolicyRequest setGpuAcceleration(String gpuAcceleration) {
        this.gpuAcceleration = gpuAcceleration;
        return this;
    }
    public String getGpuAcceleration() {
        return this.gpuAcceleration;
    }

    public CreateCenterPolicyRequest setHoverConfigMsg(String hoverConfigMsg) {
        this.hoverConfigMsg = hoverConfigMsg;
        return this;
    }
    public String getHoverConfigMsg() {
        return this.hoverConfigMsg;
    }

    public CreateCenterPolicyRequest setHtml5FileTransfer(String html5FileTransfer) {
        this.html5FileTransfer = html5FileTransfer;
        return this;
    }
    public String getHtml5FileTransfer() {
        return this.html5FileTransfer;
    }

    public CreateCenterPolicyRequest setInternetCommunicationProtocol(String internetCommunicationProtocol) {
        this.internetCommunicationProtocol = internetCommunicationProtocol;
        return this;
    }
    public String getInternetCommunicationProtocol() {
        return this.internetCommunicationProtocol;
    }

    public CreateCenterPolicyRequest setInternetPrinter(String internetPrinter) {
        this.internetPrinter = internetPrinter;
        return this;
    }
    public String getInternetPrinter() {
        return this.internetPrinter;
    }

    public CreateCenterPolicyRequest setKeyboardControl(String keyboardControl) {
        this.keyboardControl = keyboardControl;
        return this;
    }
    public String getKeyboardControl() {
        return this.keyboardControl;
    }

    public CreateCenterPolicyRequest setLocalDrive(String localDrive) {
        this.localDrive = localDrive;
        return this;
    }
    public String getLocalDrive() {
        return this.localDrive;
    }

    public CreateCenterPolicyRequest setMaxReconnectTime(Integer maxReconnectTime) {
        this.maxReconnectTime = maxReconnectTime;
        return this;
    }
    public Integer getMaxReconnectTime() {
        return this.maxReconnectTime;
    }

    public CreateCenterPolicyRequest setMcpService(String mcpService) {
        this.mcpService = mcpService;
        return this;
    }
    public String getMcpService() {
        return this.mcpService;
    }

    public CreateCenterPolicyRequest setMemoryDownGradeDuration(Integer memoryDownGradeDuration) {
        this.memoryDownGradeDuration = memoryDownGradeDuration;
        return this;
    }
    public Integer getMemoryDownGradeDuration() {
        return this.memoryDownGradeDuration;
    }

    public CreateCenterPolicyRequest setMemoryOverload(String memoryOverload) {
        this.memoryOverload = memoryOverload;
        return this;
    }
    public String getMemoryOverload() {
        return this.memoryOverload;
    }

    public CreateCenterPolicyRequest setMemoryProcessors(java.util.List<String> memoryProcessors) {
        this.memoryProcessors = memoryProcessors;
        return this;
    }
    public java.util.List<String> getMemoryProcessors() {
        return this.memoryProcessors;
    }

    public CreateCenterPolicyRequest setMemoryProtectedMode(String memoryProtectedMode) {
        this.memoryProtectedMode = memoryProtectedMode;
        return this;
    }
    public String getMemoryProtectedMode() {
        return this.memoryProtectedMode;
    }

    public CreateCenterPolicyRequest setMemoryRateLimit(Integer memoryRateLimit) {
        this.memoryRateLimit = memoryRateLimit;
        return this;
    }
    public Integer getMemoryRateLimit() {
        return this.memoryRateLimit;
    }

    public CreateCenterPolicyRequest setMemorySampleDuration(Integer memorySampleDuration) {
        this.memorySampleDuration = memorySampleDuration;
        return this;
    }
    public Integer getMemorySampleDuration() {
        return this.memorySampleDuration;
    }

    public CreateCenterPolicyRequest setMemorySingleRateLimit(Integer memorySingleRateLimit) {
        this.memorySingleRateLimit = memorySingleRateLimit;
        return this;
    }
    public Integer getMemorySingleRateLimit() {
        return this.memorySingleRateLimit;
    }

    public CreateCenterPolicyRequest setMindCenterConfig(String mindCenterConfig) {
        this.mindCenterConfig = mindCenterConfig;
        return this;
    }
    public String getMindCenterConfig() {
        return this.mindCenterConfig;
    }

    public CreateCenterPolicyRequest setMobileRestart(String mobileRestart) {
        this.mobileRestart = mobileRestart;
        return this;
    }
    public String getMobileRestart() {
        return this.mobileRestart;
    }

    public CreateCenterPolicyRequest setMobileSafeMenu(String mobileSafeMenu) {
        this.mobileSafeMenu = mobileSafeMenu;
        return this;
    }
    public String getMobileSafeMenu() {
        return this.mobileSafeMenu;
    }

    public CreateCenterPolicyRequest setMobileShutdown(String mobileShutdown) {
        this.mobileShutdown = mobileShutdown;
        return this;
    }
    public String getMobileShutdown() {
        return this.mobileShutdown;
    }

    public CreateCenterPolicyRequest setMobileWuyingKeeper(String mobileWuyingKeeper) {
        this.mobileWuyingKeeper = mobileWuyingKeeper;
        return this;
    }
    public String getMobileWuyingKeeper() {
        return this.mobileWuyingKeeper;
    }

    public CreateCenterPolicyRequest setMobileWyAssistant(String mobileWyAssistant) {
        this.mobileWyAssistant = mobileWyAssistant;
        return this;
    }
    public String getMobileWyAssistant() {
        return this.mobileWyAssistant;
    }

    public CreateCenterPolicyRequest setModelLibrary(String modelLibrary) {
        this.modelLibrary = modelLibrary;
        return this;
    }
    public String getModelLibrary() {
        return this.modelLibrary;
    }

    public CreateCenterPolicyRequest setMultiScreen(String multiScreen) {
        this.multiScreen = multiScreen;
        return this;
    }
    public String getMultiScreen() {
        return this.multiScreen;
    }

    public CreateCenterPolicyRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateCenterPolicyRequest setNetRedirect(String netRedirect) {
        this.netRedirect = netRedirect;
        return this;
    }
    public String getNetRedirect() {
        return this.netRedirect;
    }

    public CreateCenterPolicyRequest setNetRedirectRule(java.util.List<CreateCenterPolicyRequestNetRedirectRule> netRedirectRule) {
        this.netRedirectRule = netRedirectRule;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestNetRedirectRule> getNetRedirectRule() {
        return this.netRedirectRule;
    }

    public CreateCenterPolicyRequest setNoOperationDisconnect(String noOperationDisconnect) {
        this.noOperationDisconnect = noOperationDisconnect;
        return this;
    }
    public String getNoOperationDisconnect() {
        return this.noOperationDisconnect;
    }

    public CreateCenterPolicyRequest setNoOperationDisconnectTime(Integer noOperationDisconnectTime) {
        this.noOperationDisconnectTime = noOperationDisconnectTime;
        return this;
    }
    public Integer getNoOperationDisconnectTime() {
        return this.noOperationDisconnectTime;
    }

    public CreateCenterPolicyRequest setPortProxy(String portProxy) {
        this.portProxy = portProxy;
        return this;
    }
    public String getPortProxy() {
        return this.portProxy;
    }

    public CreateCenterPolicyRequest setPrinterAlert(String printerAlert) {
        this.printerAlert = printerAlert;
        return this;
    }
    public String getPrinterAlert() {
        return this.printerAlert;
    }

    public CreateCenterPolicyRequest setPrinterAlertContent(String printerAlertContent) {
        this.printerAlertContent = printerAlertContent;
        return this;
    }
    public String getPrinterAlertContent() {
        return this.printerAlertContent;
    }

    public CreateCenterPolicyRequest setPrinterAlertTitle(String printerAlertTitle) {
        this.printerAlertTitle = printerAlertTitle;
        return this;
    }
    public String getPrinterAlertTitle() {
        return this.printerAlertTitle;
    }

    public CreateCenterPolicyRequest setPrinterRedirect(String printerRedirect) {
        this.printerRedirect = printerRedirect;
        return this;
    }
    public String getPrinterRedirect() {
        return this.printerRedirect;
    }

    public CreateCenterPolicyRequest setQualityEnhancement(String qualityEnhancement) {
        this.qualityEnhancement = qualityEnhancement;
        return this;
    }
    public String getQualityEnhancement() {
        return this.qualityEnhancement;
    }

    public CreateCenterPolicyRequest setRecordEventDuration(Integer recordEventDuration) {
        this.recordEventDuration = recordEventDuration;
        return this;
    }
    public Integer getRecordEventDuration() {
        return this.recordEventDuration;
    }

    public CreateCenterPolicyRequest setRecordEventFileExts(java.util.List<String> recordEventFileExts) {
        this.recordEventFileExts = recordEventFileExts;
        return this;
    }
    public java.util.List<String> getRecordEventFileExts() {
        return this.recordEventFileExts;
    }

    public CreateCenterPolicyRequest setRecordEventFilePaths(java.util.List<String> recordEventFilePaths) {
        this.recordEventFilePaths = recordEventFilePaths;
        return this;
    }
    public java.util.List<String> getRecordEventFilePaths() {
        return this.recordEventFilePaths;
    }

    public CreateCenterPolicyRequest setRecordEventLevels(java.util.List<CreateCenterPolicyRequestRecordEventLevels> recordEventLevels) {
        this.recordEventLevels = recordEventLevels;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestRecordEventLevels> getRecordEventLevels() {
        return this.recordEventLevels;
    }

    public CreateCenterPolicyRequest setRecordEventRegisters(java.util.List<String> recordEventRegisters) {
        this.recordEventRegisters = recordEventRegisters;
        return this;
    }
    public java.util.List<String> getRecordEventRegisters() {
        return this.recordEventRegisters;
    }

    public CreateCenterPolicyRequest setRecordEvents(java.util.List<String> recordEvents) {
        this.recordEvents = recordEvents;
        return this;
    }
    public java.util.List<String> getRecordEvents() {
        return this.recordEvents;
    }

    public CreateCenterPolicyRequest setRecording(String recording) {
        this.recording = recording;
        return this;
    }
    public String getRecording() {
        return this.recording;
    }

    public CreateCenterPolicyRequest setRecordingAudio(String recordingAudio) {
        this.recordingAudio = recordingAudio;
        return this;
    }
    public String getRecordingAudio() {
        return this.recordingAudio;
    }

    public CreateCenterPolicyRequest setRecordingDuration(Integer recordingDuration) {
        this.recordingDuration = recordingDuration;
        return this;
    }
    public Integer getRecordingDuration() {
        return this.recordingDuration;
    }

    public CreateCenterPolicyRequest setRecordingEndTime(String recordingEndTime) {
        this.recordingEndTime = recordingEndTime;
        return this;
    }
    public String getRecordingEndTime() {
        return this.recordingEndTime;
    }

    public CreateCenterPolicyRequest setRecordingExpires(Integer recordingExpires) {
        this.recordingExpires = recordingExpires;
        return this;
    }
    public Integer getRecordingExpires() {
        return this.recordingExpires;
    }

    public CreateCenterPolicyRequest setRecordingFps(String recordingFps) {
        this.recordingFps = recordingFps;
        return this;
    }
    public String getRecordingFps() {
        return this.recordingFps;
    }

    public CreateCenterPolicyRequest setRecordingStartTime(String recordingStartTime) {
        this.recordingStartTime = recordingStartTime;
        return this;
    }
    public String getRecordingStartTime() {
        return this.recordingStartTime;
    }

    public CreateCenterPolicyRequest setRecordingUserNotify(String recordingUserNotify) {
        this.recordingUserNotify = recordingUserNotify;
        return this;
    }
    public String getRecordingUserNotify() {
        return this.recordingUserNotify;
    }

    public CreateCenterPolicyRequest setRecordingUserNotifyMessage(String recordingUserNotifyMessage) {
        this.recordingUserNotifyMessage = recordingUserNotifyMessage;
        return this;
    }
    public String getRecordingUserNotifyMessage() {
        return this.recordingUserNotifyMessage;
    }

    public CreateCenterPolicyRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public CreateCenterPolicyRequest setRemoteCoordinate(String remoteCoordinate) {
        this.remoteCoordinate = remoteCoordinate;
        return this;
    }
    public String getRemoteCoordinate() {
        return this.remoteCoordinate;
    }

    public CreateCenterPolicyRequest setResetDesktop(String resetDesktop) {
        this.resetDesktop = resetDesktop;
        return this;
    }
    public String getResetDesktop() {
        return this.resetDesktop;
    }

    public CreateCenterPolicyRequest setResolutionDpi(Integer resolutionDpi) {
        this.resolutionDpi = resolutionDpi;
        return this;
    }
    public Integer getResolutionDpi() {
        return this.resolutionDpi;
    }

    public CreateCenterPolicyRequest setResolutionHeight(Integer resolutionHeight) {
        this.resolutionHeight = resolutionHeight;
        return this;
    }
    public Integer getResolutionHeight() {
        return this.resolutionHeight;
    }

    public CreateCenterPolicyRequest setResolutionModel(String resolutionModel) {
        this.resolutionModel = resolutionModel;
        return this;
    }
    public String getResolutionModel() {
        return this.resolutionModel;
    }

    public CreateCenterPolicyRequest setResolutionWidth(Integer resolutionWidth) {
        this.resolutionWidth = resolutionWidth;
        return this;
    }
    public Integer getResolutionWidth() {
        return this.resolutionWidth;
    }

    public CreateCenterPolicyRequest setResourceType(String resourceType) {
        this.resourceType = resourceType;
        return this;
    }
    public String getResourceType() {
        return this.resourceType;
    }

    public CreateCenterPolicyRequest setSafeMenu(String safeMenu) {
        this.safeMenu = safeMenu;
        return this;
    }
    public String getSafeMenu() {
        return this.safeMenu;
    }

    public CreateCenterPolicyRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public CreateCenterPolicyRequest setScopeValue(java.util.List<String> scopeValue) {
        this.scopeValue = scopeValue;
        return this;
    }
    public java.util.List<String> getScopeValue() {
        return this.scopeValue;
    }

    public CreateCenterPolicyRequest setScreenDisplayMode(String screenDisplayMode) {
        this.screenDisplayMode = screenDisplayMode;
        return this;
    }
    public String getScreenDisplayMode() {
        return this.screenDisplayMode;
    }

    public CreateCenterPolicyRequest setSessionMaxRateKbps(Integer sessionMaxRateKbps) {
        this.sessionMaxRateKbps = sessionMaxRateKbps;
        return this;
    }
    public Integer getSessionMaxRateKbps() {
        return this.sessionMaxRateKbps;
    }

    public CreateCenterPolicyRequest setSmoothEnhancement(String smoothEnhancement) {
        this.smoothEnhancement = smoothEnhancement;
        return this;
    }
    public String getSmoothEnhancement() {
        return this.smoothEnhancement;
    }

    public CreateCenterPolicyRequest setStatusMonitor(String statusMonitor) {
        this.statusMonitor = statusMonitor;
        return this;
    }
    public String getStatusMonitor() {
        return this.statusMonitor;
    }

    public CreateCenterPolicyRequest setStreamingMode(String streamingMode) {
        this.streamingMode = streamingMode;
        return this;
    }
    public String getStreamingMode() {
        return this.streamingMode;
    }

    public CreateCenterPolicyRequest setTargetFps(Integer targetFps) {
        this.targetFps = targetFps;
        return this;
    }
    public Integer getTargetFps() {
        return this.targetFps;
    }

    public CreateCenterPolicyRequest setTaskbar(String taskbar) {
        this.taskbar = taskbar;
        return this;
    }
    public String getTaskbar() {
        return this.taskbar;
    }

    public CreateCenterPolicyRequest setThreeScreen(String threeScreen) {
        this.threeScreen = threeScreen;
        return this;
    }
    public String getThreeScreen() {
        return this.threeScreen;
    }

    public CreateCenterPolicyRequest setUsbRedirect(String usbRedirect) {
        this.usbRedirect = usbRedirect;
        return this;
    }
    public String getUsbRedirect() {
        return this.usbRedirect;
    }

    public CreateCenterPolicyRequest setUsbSupplyRedirectRule(java.util.List<CreateCenterPolicyRequestUsbSupplyRedirectRule> usbSupplyRedirectRule) {
        this.usbSupplyRedirectRule = usbSupplyRedirectRule;
        return this;
    }
    public java.util.List<CreateCenterPolicyRequestUsbSupplyRedirectRule> getUsbSupplyRedirectRule() {
        return this.usbSupplyRedirectRule;
    }

    public CreateCenterPolicyRequest setUseTime(String useTime) {
        this.useTime = useTime;
        return this;
    }
    public String getUseTime() {
        return this.useTime;
    }

    public CreateCenterPolicyRequest setVideoEncAvgKbps(Integer videoEncAvgKbps) {
        this.videoEncAvgKbps = videoEncAvgKbps;
        return this;
    }
    public Integer getVideoEncAvgKbps() {
        return this.videoEncAvgKbps;
    }

    public CreateCenterPolicyRequest setVideoEncMaxQP(Integer videoEncMaxQP) {
        this.videoEncMaxQP = videoEncMaxQP;
        return this;
    }
    public Integer getVideoEncMaxQP() {
        return this.videoEncMaxQP;
    }

    public CreateCenterPolicyRequest setVideoEncMinQP(Integer videoEncMinQP) {
        this.videoEncMinQP = videoEncMinQP;
        return this;
    }
    public Integer getVideoEncMinQP() {
        return this.videoEncMinQP;
    }

    public CreateCenterPolicyRequest setVideoEncPeakKbps(Integer videoEncPeakKbps) {
        this.videoEncPeakKbps = videoEncPeakKbps;
        return this;
    }
    public Integer getVideoEncPeakKbps() {
        return this.videoEncPeakKbps;
    }

    public CreateCenterPolicyRequest setVideoEncPolicy(String videoEncPolicy) {
        this.videoEncPolicy = videoEncPolicy;
        return this;
    }
    public String getVideoEncPolicy() {
        return this.videoEncPolicy;
    }

    public CreateCenterPolicyRequest setVideoRedirect(String videoRedirect) {
        this.videoRedirect = videoRedirect;
        return this;
    }
    public String getVideoRedirect() {
        return this.videoRedirect;
    }

    public CreateCenterPolicyRequest setVisualQuality(String visualQuality) {
        this.visualQuality = visualQuality;
        return this;
    }
    public String getVisualQuality() {
        return this.visualQuality;
    }

    public CreateCenterPolicyRequest setWatermark(String watermark) {
        this.watermark = watermark;
        return this;
    }
    public String getWatermark() {
        return this.watermark;
    }

    public CreateCenterPolicyRequest setWatermarkAntiCam(String watermarkAntiCam) {
        this.watermarkAntiCam = watermarkAntiCam;
        return this;
    }
    public String getWatermarkAntiCam() {
        return this.watermarkAntiCam;
    }

    public CreateCenterPolicyRequest setWatermarkColor(Integer watermarkColor) {
        this.watermarkColor = watermarkColor;
        return this;
    }
    public Integer getWatermarkColor() {
        return this.watermarkColor;
    }

    public CreateCenterPolicyRequest setWatermarkColumnAmount(Integer watermarkColumnAmount) {
        this.watermarkColumnAmount = watermarkColumnAmount;
        return this;
    }
    public Integer getWatermarkColumnAmount() {
        return this.watermarkColumnAmount;
    }

    public CreateCenterPolicyRequest setWatermarkCustomText(String watermarkCustomText) {
        this.watermarkCustomText = watermarkCustomText;
        return this;
    }
    public String getWatermarkCustomText() {
        return this.watermarkCustomText;
    }

    public CreateCenterPolicyRequest setWatermarkDegree(Double watermarkDegree) {
        this.watermarkDegree = watermarkDegree;
        return this;
    }
    public Double getWatermarkDegree() {
        return this.watermarkDegree;
    }

    public CreateCenterPolicyRequest setWatermarkFontSize(Integer watermarkFontSize) {
        this.watermarkFontSize = watermarkFontSize;
        return this;
    }
    public Integer getWatermarkFontSize() {
        return this.watermarkFontSize;
    }

    public CreateCenterPolicyRequest setWatermarkFontStyle(String watermarkFontStyle) {
        this.watermarkFontStyle = watermarkFontStyle;
        return this;
    }
    public String getWatermarkFontStyle() {
        return this.watermarkFontStyle;
    }

    public CreateCenterPolicyRequest setWatermarkPower(String watermarkPower) {
        this.watermarkPower = watermarkPower;
        return this;
    }
    public String getWatermarkPower() {
        return this.watermarkPower;
    }

    public CreateCenterPolicyRequest setWatermarkRowAmount(Integer watermarkRowAmount) {
        this.watermarkRowAmount = watermarkRowAmount;
        return this;
    }
    public Integer getWatermarkRowAmount() {
        return this.watermarkRowAmount;
    }

    public CreateCenterPolicyRequest setWatermarkSecurity(String watermarkSecurity) {
        this.watermarkSecurity = watermarkSecurity;
        return this;
    }
    public String getWatermarkSecurity() {
        return this.watermarkSecurity;
    }

    public CreateCenterPolicyRequest setWatermarkShadow(String watermarkShadow) {
        this.watermarkShadow = watermarkShadow;
        return this;
    }
    public String getWatermarkShadow() {
        return this.watermarkShadow;
    }

    public CreateCenterPolicyRequest setWatermarkTransparencyValue(Integer watermarkTransparencyValue) {
        this.watermarkTransparencyValue = watermarkTransparencyValue;
        return this;
    }
    public Integer getWatermarkTransparencyValue() {
        return this.watermarkTransparencyValue;
    }

    public CreateCenterPolicyRequest setWatermarkType(String watermarkType) {
        this.watermarkType = watermarkType;
        return this;
    }
    public String getWatermarkType() {
        return this.watermarkType;
    }

    public CreateCenterPolicyRequest setWuyingKeeper(String wuyingKeeper) {
        this.wuyingKeeper = wuyingKeeper;
        return this;
    }
    public String getWuyingKeeper() {
        return this.wuyingKeeper;
    }

    public CreateCenterPolicyRequest setWyAssistant(String wyAssistant) {
        this.wyAssistant = wyAssistant;
        return this;
    }
    public String getWyAssistant() {
        return this.wyAssistant;
    }

    public static class CreateCenterPolicyRequestAppScreenshotBuckets extends TeaModel {
        /**
         * <p>The name of the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>my-bucket-01</p>
         */
        @NameInMap("BucketName")
        public String bucketName;

        /**
         * <p>The region where the user&quot;s OSS bucket is located. It must be the same as the actual region of the bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("BucketRegionId")
        public String bucketRegionId;

        public static CreateCenterPolicyRequestAppScreenshotBuckets build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestAppScreenshotBuckets self = new CreateCenterPolicyRequestAppScreenshotBuckets();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestAppScreenshotBuckets setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateCenterPolicyRequestAppScreenshotBuckets setBucketRegionId(String bucketRegionId) {
            this.bucketRegionId = bucketRegionId;
            return this;
        }
        public String getBucketRegionId() {
            return this.bucketRegionId;
        }

    }

    public static class CreateCenterPolicyRequestAuthorizeAccessPolicyRule extends TeaModel {
        /**
         * <p>The client access IP address range, which is an IPv4 CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>47.100.XX.XX/16</p>
         */
        @NameInMap("CidrIp")
        public String cidrIp;

        /**
         * <p>The description of the client IP address whitelist.</p>
         * 
         * <strong>example:</strong>
         * <p>Corporate office CIDR block</p>
         */
        @NameInMap("Description")
        public String description;

        public static CreateCenterPolicyRequestAuthorizeAccessPolicyRule build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestAuthorizeAccessPolicyRule self = new CreateCenterPolicyRequestAuthorizeAccessPolicyRule();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestAuthorizeAccessPolicyRule setCidrIp(String cidrIp) {
            this.cidrIp = cidrIp;
            return this;
        }
        public String getCidrIp() {
            return this.cidrIp;
        }

        public CreateCenterPolicyRequestAuthorizeAccessPolicyRule setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

    }

    public static class CreateCenterPolicyRequestAuthorizeSecurityPolicyRule extends TeaModel {
        /**
         * <p>The destination of the security group control rule, which is an IPv4 CIDR block.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.XX.XX/8</p>
         */
        @NameInMap("CidrIp")
        public String cidrIp;

        /**
         * <p>The description of the security group control rule.</p>
         * 
         * <strong>example:</strong>
         * <p>Allow access to the internal R&amp;D environment</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The protocol type of the security group control rule.</p>
         * 
         * <strong>example:</strong>
         * <p>TCP</p>
         */
        @NameInMap("IpProtocol")
        public String ipProtocol;

        /**
         * <p>The authorization policy of the security group control rule.</p>
         * 
         * <strong>example:</strong>
         * <p>accept</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The port range of the security group control rule. The valid port range depends on the value of the IpProtocol parameter:</p>
         * <ul>
         * <li>TCP or UDP: 1 to 65535. Use a forward slash (/) to separate the start port and the end port. Example: 1/200.</li>
         * <li>ICMP: -1/-1.</li>
         * <li>GRE: -1/-1.</li>
         * <li>all: -1/-1.</li>
         * </ul>
         * <p>For more information about common ports used by typical applications, see <a href="https://help.aliyun.com/document_detail/40724.html">Common ports</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>22/22</p>
         */
        @NameInMap("PortRange")
        public String portRange;

        /**
         * <p>The priority of the security group control rule. A smaller value indicates a higher priority.<br>Valid values: 1 to 60.<br>Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Priority")
        public String priority;

        /**
         * <p>The rule direction of the security group control rule.</p>
         * 
         * <strong>example:</strong>
         * <p>inflow</p>
         */
        @NameInMap("Type")
        public String type;

        public static CreateCenterPolicyRequestAuthorizeSecurityPolicyRule build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestAuthorizeSecurityPolicyRule self = new CreateCenterPolicyRequestAuthorizeSecurityPolicyRule();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setCidrIp(String cidrIp) {
            this.cidrIp = cidrIp;
            return this;
        }
        public String getCidrIp() {
            return this.cidrIp;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setIpProtocol(String ipProtocol) {
            this.ipProtocol = ipProtocol;
            return this;
        }
        public String getIpProtocol() {
            return this.ipProtocol;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setPortRange(String portRange) {
            this.portRange = portRange;
            return this;
        }
        public String getPortRange() {
            return this.portRange;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setPriority(String priority) {
            this.priority = priority;
            return this;
        }
        public String getPriority() {
            return this.priority;
        }

        public CreateCenterPolicyRequestAuthorizeSecurityPolicyRule setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateCenterPolicyRequestClientType extends TeaModel {
        /**
         * <p>The client type for logon method control.</p>
         * 
         * <strong>example:</strong>
         * <p>windows</p>
         */
        @NameInMap("ClientType")
        public String clientType;

        /**
         * <p>Specifies whether to allow a specific type of client to log on to the cloud desktop.</p>
         * <blockquote>
         * <p>If you do not configure the <code>ClientType</code> parameter, all types of clients are allowed to log on to the cloud desktop by default.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>off</p>
         */
        @NameInMap("Status")
        public String status;

        public static CreateCenterPolicyRequestClientType build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestClientType self = new CreateCenterPolicyRequestClientType();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestClientType setClientType(String clientType) {
            this.clientType = clientType;
            return this;
        }
        public String getClientType() {
            return this.clientType;
        }

        public CreateCenterPolicyRequestClientType setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class CreateCenterPolicyRequestClipboardGraineds extends TeaModel {
        /**
         * <p>The maximum size of a single clipboard transfer. This parameter must be used together with the size unit parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("ClipboardSize")
        public Integer clipboardSize;

        /**
         * <p>The unit of the maximum size for a single clipboard transfer.</p>
         * 
         * <strong>example:</strong>
         * <p>MB</p>
         */
        @NameInMap("ClipboardSizeUnit")
        public String clipboardSizeUnit;

        /**
         * <p>The fine-grained clipboard control type. Valid values:</p>
         * <ul>
         * <li>off: Disabled.</li>
         * <li>read: Read-only.</li>
         * <li>write: Write-only.</li>
         * <li>readwrite: Read and write.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>readwrite</p>
         */
        @NameInMap("ClipboardType")
        public String clipboardType;

        /**
         * <p>The content type for fine-grained clipboard control. Valid values:</p>
         * <ul>
         * <li>text: Text.</li>
         * <li>richtext: Rich text.</li>
         * <li>file: File.</li>
         * <li>picture: Image.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("GrainedType")
        public String grainedType;

        /**
         * <p>The maximum size of a single clipboard transfer to the cloud computer. This parameter must be used together with the inbound size unit parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("InClipboardSize")
        public Integer inClipboardSize;

        /**
         * <p>The unit of the maximum size for a single clipboard transfer to the cloud computer.</p>
         * 
         * <strong>example:</strong>
         * <p>MB</p>
         */
        @NameInMap("InClipboardSizeUnit")
        public String inClipboardSizeUnit;

        /**
         * <p>The maximum size of a single clipboard transfer from the cloud computer. This parameter must be used together with the outbound size unit parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("OutClipboardSize")
        public Integer outClipboardSize;

        /**
         * <p>The unit of the maximum size for a single clipboard transfer from the cloud computer.</p>
         * 
         * <strong>example:</strong>
         * <p>MB</p>
         */
        @NameInMap("OutClipboardSizeUnit")
        public String outClipboardSizeUnit;

        public static CreateCenterPolicyRequestClipboardGraineds build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestClipboardGraineds self = new CreateCenterPolicyRequestClipboardGraineds();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestClipboardGraineds setClipboardSize(Integer clipboardSize) {
            this.clipboardSize = clipboardSize;
            return this;
        }
        public Integer getClipboardSize() {
            return this.clipboardSize;
        }

        public CreateCenterPolicyRequestClipboardGraineds setClipboardSizeUnit(String clipboardSizeUnit) {
            this.clipboardSizeUnit = clipboardSizeUnit;
            return this;
        }
        public String getClipboardSizeUnit() {
            return this.clipboardSizeUnit;
        }

        public CreateCenterPolicyRequestClipboardGraineds setClipboardType(String clipboardType) {
            this.clipboardType = clipboardType;
            return this;
        }
        public String getClipboardType() {
            return this.clipboardType;
        }

        public CreateCenterPolicyRequestClipboardGraineds setGrainedType(String grainedType) {
            this.grainedType = grainedType;
            return this;
        }
        public String getGrainedType() {
            return this.grainedType;
        }

        public CreateCenterPolicyRequestClipboardGraineds setInClipboardSize(Integer inClipboardSize) {
            this.inClipboardSize = inClipboardSize;
            return this;
        }
        public Integer getInClipboardSize() {
            return this.inClipboardSize;
        }

        public CreateCenterPolicyRequestClipboardGraineds setInClipboardSizeUnit(String inClipboardSizeUnit) {
            this.inClipboardSizeUnit = inClipboardSizeUnit;
            return this;
        }
        public String getInClipboardSizeUnit() {
            return this.inClipboardSizeUnit;
        }

        public CreateCenterPolicyRequestClipboardGraineds setOutClipboardSize(Integer outClipboardSize) {
            this.outClipboardSize = outClipboardSize;
            return this;
        }
        public Integer getOutClipboardSize() {
            return this.outClipboardSize;
        }

        public CreateCenterPolicyRequestClipboardGraineds setOutClipboardSizeUnit(String outClipboardSizeUnit) {
            this.outClipboardSizeUnit = outClipboardSizeUnit;
            return this;
        }
        public String getOutClipboardSizeUnit() {
            return this.outClipboardSizeUnit;
        }

    }

    public static class CreateCenterPolicyRequestDeviceRedirects extends TeaModel {
        /**
         * <p>The device type.</p>
         * 
         * <strong>example:</strong>
         * <p>camera</p>
         */
        @NameInMap("DeviceType")
        public String deviceType;

        /**
         * <p>The redirection type.</p>
         * 
         * <strong>example:</strong>
         * <p>usbRedirect</p>
         */
        @NameInMap("RedirectType")
        public String redirectType;

        public static CreateCenterPolicyRequestDeviceRedirects build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestDeviceRedirects self = new CreateCenterPolicyRequestDeviceRedirects();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestDeviceRedirects setDeviceType(String deviceType) {
            this.deviceType = deviceType;
            return this;
        }
        public String getDeviceType() {
            return this.deviceType;
        }

        public CreateCenterPolicyRequestDeviceRedirects setRedirectType(String redirectType) {
            this.redirectType = redirectType;
            return this;
        }
        public String getRedirectType() {
            return this.redirectType;
        }

    }

    public static class CreateCenterPolicyRequestDeviceRules extends TeaModel {
        /**
         * <p>The device name.</p>
         * 
         * <strong>example:</strong>
         * <p>sandisk</p>
         */
        @NameInMap("DeviceName")
        public String deviceName;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0x55b1</p>
         */
        @NameInMap("DevicePid")
        public String devicePid;

        /**
         * <p>The peripheral type.</p>
         * 
         * <strong>example:</strong>
         * <p>storage</p>
         */
        @NameInMap("DeviceType")
        public String deviceType;

        /**
         * <p>The vendor ID. For more information, see <a href="https://www.usb.org/sites/default/files/vendor_ids032322.pdf_1.pdf">Valid USB Vendor IDs (VIDs)</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>0x0781</p>
         */
        @NameInMap("DeviceVid")
        public String deviceVid;

        /**
         * <p>The link optimization command.</p>
         * 
         * <strong>example:</strong>
         * <p>2:0</p>
         */
        @NameInMap("OptCommand")
        public String optCommand;

        /**
         * <p>The platform types to which the device rules apply.</p>
         * 
         * <strong>example:</strong>
         * <p>Windows</p>
         */
        @NameInMap("Platforms")
        public String platforms;

        /**
         * <p>The redirection type.</p>
         * 
         * <strong>example:</strong>
         * <p>usbRedirect</p>
         */
        @NameInMap("RedirectType")
        public String redirectType;

        public static CreateCenterPolicyRequestDeviceRules build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestDeviceRules self = new CreateCenterPolicyRequestDeviceRules();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestDeviceRules setDeviceName(String deviceName) {
            this.deviceName = deviceName;
            return this;
        }
        public String getDeviceName() {
            return this.deviceName;
        }

        public CreateCenterPolicyRequestDeviceRules setDevicePid(String devicePid) {
            this.devicePid = devicePid;
            return this;
        }
        public String getDevicePid() {
            return this.devicePid;
        }

        public CreateCenterPolicyRequestDeviceRules setDeviceType(String deviceType) {
            this.deviceType = deviceType;
            return this;
        }
        public String getDeviceType() {
            return this.deviceType;
        }

        public CreateCenterPolicyRequestDeviceRules setDeviceVid(String deviceVid) {
            this.deviceVid = deviceVid;
            return this;
        }
        public String getDeviceVid() {
            return this.deviceVid;
        }

        public CreateCenterPolicyRequestDeviceRules setOptCommand(String optCommand) {
            this.optCommand = optCommand;
            return this;
        }
        public String getOptCommand() {
            return this.optCommand;
        }

        public CreateCenterPolicyRequestDeviceRules setPlatforms(String platforms) {
            this.platforms = platforms;
            return this;
        }
        public String getPlatforms() {
            return this.platforms;
        }

        public CreateCenterPolicyRequestDeviceRules setRedirectType(String redirectType) {
            this.redirectType = redirectType;
            return this;
        }
        public String getRedirectType() {
            return this.redirectType;
        }

    }

    public static class CreateCenterPolicyRequestDomainResolveRule extends TeaModel {
        /**
         * <p>The policy description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test rule</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>*.example.com</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The resolution policy.</p>
         * 
         * <strong>example:</strong>
         * <p>allow</p>
         */
        @NameInMap("Policy")
        public String policy;

        public static CreateCenterPolicyRequestDomainResolveRule build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestDomainResolveRule self = new CreateCenterPolicyRequestDomainResolveRule();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestDomainResolveRule setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCenterPolicyRequestDomainResolveRule setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public CreateCenterPolicyRequestDomainResolveRule setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

    }

    public static class CreateCenterPolicyRequestNetRedirectRule extends TeaModel {
        /**
         * <p>The domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>*.example.com</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The redirection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>allow</p>
         */
        @NameInMap("Policy")
        public String policy;

        /**
         * <p>The rule type.</p>
         * 
         * <strong>example:</strong>
         * <p>domain</p>
         */
        @NameInMap("RuleType")
        public String ruleType;

        public static CreateCenterPolicyRequestNetRedirectRule build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestNetRedirectRule self = new CreateCenterPolicyRequestNetRedirectRule();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestNetRedirectRule setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public CreateCenterPolicyRequestNetRedirectRule setPolicy(String policy) {
            this.policy = policy;
            return this;
        }
        public String getPolicy() {
            return this.policy;
        }

        public CreateCenterPolicyRequestNetRedirectRule setRuleType(String ruleType) {
            this.ruleType = ruleType;
            return this;
        }
        public String getRuleType() {
            return this.ruleType;
        }

    }

    public static class CreateCenterPolicyRequestRecordEventLevels extends TeaModel {
        /**
         * <p>The event level.</p>
         * 
         * <strong>example:</strong>
         * <p>HIGH</p>
         */
        @NameInMap("EventLevel")
        public String eventLevel;

        /**
         * <p>The event type.</p>
         * 
         * <strong>example:</strong>
         * <p>StartApplication</p>
         */
        @NameInMap("EventType")
        public String eventType;

        public static CreateCenterPolicyRequestRecordEventLevels build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestRecordEventLevels self = new CreateCenterPolicyRequestRecordEventLevels();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestRecordEventLevels setEventLevel(String eventLevel) {
            this.eventLevel = eventLevel;
            return this;
        }
        public String getEventLevel() {
            return this.eventLevel;
        }

        public CreateCenterPolicyRequestRecordEventLevels setEventType(String eventType) {
            this.eventType = eventType;
            return this;
        }
        public String getEventType() {
            return this.eventType;
        }

    }

    public static class CreateCenterPolicyRequestUsbSupplyRedirectRule extends TeaModel {
        /**
         * <p>The rule description.</p>
         * 
         * <strong>example:</strong>
         * <p>Test rule</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The product ID.</p>
         * 
         * <strong>example:</strong>
         * <p>08**</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The USB redirection type.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("UsbRedirectType")
        public String usbRedirectType;

        /**
         * <p>The USB redirection rule type.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("UsbRuleType")
        public String usbRuleType;

        /**
         * <p>The vendor ID. For more information, see <a href="https://www.usb.org/sites/default/files/vendor_ids032322.pdf_1.pdf">Valid USB Vendor IDs (VIDs)</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>04**</p>
         */
        @NameInMap("VendorId")
        public String vendorId;

        public static CreateCenterPolicyRequestUsbSupplyRedirectRule build(java.util.Map<String, ?> map) throws Exception {
            CreateCenterPolicyRequestUsbSupplyRedirectRule self = new CreateCenterPolicyRequestUsbSupplyRedirectRule();
            return TeaModel.build(map, self);
        }

        public CreateCenterPolicyRequestUsbSupplyRedirectRule setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateCenterPolicyRequestUsbSupplyRedirectRule setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public CreateCenterPolicyRequestUsbSupplyRedirectRule setUsbRedirectType(String usbRedirectType) {
            this.usbRedirectType = usbRedirectType;
            return this;
        }
        public String getUsbRedirectType() {
            return this.usbRedirectType;
        }

        public CreateCenterPolicyRequestUsbSupplyRedirectRule setUsbRuleType(String usbRuleType) {
            this.usbRuleType = usbRuleType;
            return this;
        }
        public String getUsbRuleType() {
            return this.usbRuleType;
        }

        public CreateCenterPolicyRequestUsbSupplyRedirectRule setVendorId(String vendorId) {
            this.vendorId = vendorId;
            return this;
        }
        public String getVendorId() {
            return this.vendorId;
        }

    }

}
