package com.faendir.awscdkkt.generated.services.licensemanagerlinuxsubscriptions

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.licensemanagerlinuxsubscriptions.CfnSubscriptionProvider
import software.amazon.awscdk.services.licensemanagerlinuxsubscriptions.CfnSubscriptionProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSubscriptionProvider(
  id: String,
  props: CfnSubscriptionProviderProps,
  initializer: @AwsCdkDsl CfnSubscriptionProvider.() -> Unit = {},
): CfnSubscriptionProvider = CfnSubscriptionProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSubscriptionProvider(id: String, initializer: @AwsCdkDsl CfnSubscriptionProvider.Builder.() -> Unit = {}): CfnSubscriptionProvider = CfnSubscriptionProvider.Builder.create(this, id).apply(initializer).build()
