package com.faendir.awscdkkt.generated.services.ssmguiconnect

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ssmguiconnect.CfnPreferences
import software.amazon.awscdk.services.ssmguiconnect.CfnPreferencesProps
import software.constructs.Construct

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPreferences(id: String, initializer: @AwsCdkDsl CfnPreferences.() -> Unit = {}): CfnPreferences = CfnPreferences(this, id).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.cfnPreferences(
  id: String,
  props: CfnPreferencesProps,
  initializer: @AwsCdkDsl CfnPreferences.() -> Unit = {},
): CfnPreferences = CfnPreferences(this, id, props).apply(initializer)

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun Construct.buildCfnPreferences(id: String, initializer: @AwsCdkDsl CfnPreferences.Builder.() -> Unit = {}): CfnPreferences = CfnPreferences.Builder.create(this, id).apply(initializer).build()
