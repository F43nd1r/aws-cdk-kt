package com.faendir.awscdkkt.generated.services.securitylake

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.securitylake.CfnSubscriber
import software.amazon.awscdk.services.securitylake.CfnSubscriberProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubscriber(
  id: String,
  props: CfnSubscriberProps,
  initializer: @AwsCdkDsl CfnSubscriber.() -> Unit = {},
): CfnSubscriber = CfnSubscriber(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubscriber(id: String, initializer: @AwsCdkDsl CfnSubscriber.Builder.() -> Unit = {}): CfnSubscriber = CfnSubscriber.Builder.create(this, id).apply(initializer).build()
