package com.faendir.awscdkkt.generated.services.ec2

import com.faendir.awscdkkt.AwsCdkDsl
import javax.`annotation`.processing.Generated
import kotlin.Number
import kotlin.String
import kotlin.Unit
import software.amazon.awscdk.services.ec2.InterfaceVpcEndpointAwsService

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildInterfaceVpcEndpointAwsService(name: String, initializer: @AwsCdkDsl InterfaceVpcEndpointAwsService.Builder.() -> Unit = {}): InterfaceVpcEndpointAwsService = InterfaceVpcEndpointAwsService.Builder.create(name).apply(initializer).build()

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildInterfaceVpcEndpointAwsService(
  name: String,
  prefix: String,
  initializer: @AwsCdkDsl InterfaceVpcEndpointAwsService.Builder.() -> Unit = {},
): InterfaceVpcEndpointAwsService = InterfaceVpcEndpointAwsService.Builder.create(name, prefix).apply(initializer).build()

@Generated("com.faendir.awscdkkt.AwsCdkDsl")
public fun buildInterfaceVpcEndpointAwsService(
  name: String,
  prefix: String,
  port: Number,
  initializer: @AwsCdkDsl InterfaceVpcEndpointAwsService.Builder.() -> Unit = {},
): InterfaceVpcEndpointAwsService = InterfaceVpcEndpointAwsService.Builder.create(name, prefix, port).apply(initializer).build()
