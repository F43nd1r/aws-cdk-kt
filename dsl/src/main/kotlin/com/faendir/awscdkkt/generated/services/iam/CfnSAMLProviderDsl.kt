package com.faendir.awscdkkt.generated.services.iam

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.iam.CfnSAMLProvider
import software.amazon.awscdk.services.iam.CfnSAMLProviderProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSAMLProvider(id: String, initializer: @AwsCdkDsl CfnSAMLProvider.() -> Unit = {}): CfnSAMLProvider = CfnSAMLProvider(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnSAMLProvider(
  id: String,
  props: CfnSAMLProviderProps,
  initializer: @AwsCdkDsl CfnSAMLProvider.() -> Unit = {},
): CfnSAMLProvider = CfnSAMLProvider(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnSAMLProvider(id: String, initializer: @AwsCdkDsl CfnSAMLProvider.Builder.() -> Unit = {}): CfnSAMLProvider = CfnSAMLProvider.Builder.create(this, id).apply(initializer).build()
