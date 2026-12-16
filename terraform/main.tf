terraform {
  required_providers {
    render = {
      source  = "render-oss/render"
      version = "1.9.2"
    }
  }
}

provider "render" {
  owner_id = var.render_owner_id
}

resource "render_web_service" "franquicias_api" {
  name           = "franquicias-api"
  plan           = "free"
  region         = "ohio"
  environment_id = "evm-dcgucpqvcj2c7397p2cg"

  runtime_source = {
    docker = {
      repo_url        = "https://github.com/leloyx3/franquicias-api"
      branch          = "main"
      dockerfile_path = "./Dockerfile"
      context         = "."
      auto_deploy     = true
    }
  }

  lifecycle {
    prevent_destroy = true
    ignore_changes  = [env_vars]
  }
}