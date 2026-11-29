package com.faendir.awscdkkt.generated.services.bedrockagentcore

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.bedrockagentcore.CfnConsentPortal
import software.amazon.awscdk.services.bedrockagentcore.CfnConsentPortalProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnConsentPortal(
  id: String,
  props: CfnConsentPortalProps,
  initializer: @AwsCdkDsl CfnConsentPortal.() -> Unit = {},
): CfnConsentPortal = CfnConsentPortal(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnConsentPortal(id: String, initializer: @AwsCdkDsl CfnConsentPortal.Builder.() -> Unit = {}): CfnConsentPortal = CfnConsentPortal.Builder.create(this, id).apply(initializer).build()
